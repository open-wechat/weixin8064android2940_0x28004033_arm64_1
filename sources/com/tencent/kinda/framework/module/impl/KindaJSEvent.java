package com.tencent.kinda.framework.module.impl;

import android.content.Intent;
import com.tencent.kinda.gen.KJSEvent;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class KindaJSEvent implements KJSEvent {
    private static final String TAG = "MicroMsg.KindaJSEvent";
    private KindaJsEventDelegate mDelegate;

    @Deprecated
    private v9 mIMMOnActivityResult;

    @Deprecated
    private int mRequestCode;

    @Deprecated
    private int mResultCode = 0;
    private KindaJSEventType mEventType = KindaJSEventType.WEB;

    public interface KindaJsEventDelegate extends KJSEvent {
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
        KindaJsEventDelegate kindaJsEventDelegate = this.mDelegate;
        if (kindaJsEventDelegate != null) {
            kindaJsEventDelegate.kindaCloseWebViewImpl(z16, voidCallback);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_jsapi_close_page_after_pay", z16 ? 1 : 0);
        m2.j(TAG, "[kindaCloseWebViewImpl] The data from JsApiPayUseCase: isCloseWebView: %b", Boolean.valueOf(z16));
        v9 v9Var = this.mIMMOnActivityResult;
        if (v9Var != null) {
            v9Var.mmOnActivityResult(this.mRequestCode, this.mResultCode, intent);
        }
        if (voidCallback != null) {
            voidCallback.call();
        }
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public void kindaEndWithResult(String str, HashMap<String, String> map) {
        String str2;
        int i16;
        String str3;
        KindaJsEventDelegate kindaJsEventDelegate = this.mDelegate;
        if (kindaJsEventDelegate != null) {
            kindaJsEventDelegate.kindaEndWithResult(str, map);
            return;
        }
        if (map != null) {
            i16 = "pending".equals(map.get("pay_status")) ? 0 : "fail".equals(map.get("pay_status")) ? 1 : -1;
            str2 = map.get("err_code");
            str3 = map.get("err_desc");
        } else {
            str2 = "";
            i16 = -1;
            str3 = "";
        }
        m2.j(TAG, "[kindaEndWithResult] The data from JsApiPayUseCase: result: %s, pay_status(isClearFailure): %d, err_code: %s, err_desc: %s", str, Integer.valueOf(i16), str2, str3);
        Intent intent = new Intent();
        this.mResultCode = 0;
        if (str.endsWith("ok")) {
            this.mResultCode = -1;
            intent.putExtra("key_is_clear_failure", i16);
        } else if (str.endsWith("fail")) {
            this.mResultCode = 5;
            intent.putExtra("key_jsapi_pay_err_code", str2);
            intent.putExtra("key_jsapi_pay_err_msg", str3);
            intent.putExtra("key_is_clear_failure", i16);
        }
        intent.putExtra("key_pay_fail_reason", map.get("fail_reason"));
        intent.putExtra("key_pay_completed_data", map.get("payCompletedData"));
        m2.j(TAG, "has fail_reason: %s, has payCompletedData: %s", map.get("fail_reason"), map.get("payCompletedData"));
        v9 v9Var = this.mIMMOnActivityResult;
        if (v9Var != null) {
            v9Var.mmOnActivityResult(this.mRequestCode, this.mResultCode, intent);
        }
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public KindaJSEventType kindaGetType() {
        KindaJsEventDelegate kindaJsEventDelegate = this.mDelegate;
        return kindaJsEventDelegate != null ? kindaJsEventDelegate.kindaGetType() : this.mEventType;
    }

    public void setDelegate(KindaJsEventDelegate kindaJsEventDelegate) {
        this.mDelegate = kindaJsEventDelegate;
    }

    public void setIMMOnActivityResult(v9 v9Var) {
        this.mIMMOnActivityResult = v9Var;
    }

    public void setRequestCode(int i16) {
        this.mRequestCode = i16;
    }

    public void setType(KindaJSEventType kindaJSEventType) {
        this.mEventType = kindaJSEventType;
    }
}
