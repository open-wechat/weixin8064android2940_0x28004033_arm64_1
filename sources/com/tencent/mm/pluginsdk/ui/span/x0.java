package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI;
import com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI$$a;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import xp4.l3;

/* loaded from: classes4.dex */
public class x0 extends ClickableSpan implements ww4.a {
    private static final String TAG = "MicroMsg.PressableClickSpan";
    private byte _hellAccFlag_;
    private boolean isPressed;
    private a mAdTagClickCallback;
    private int mAdTagClickScene;
    private int mBgColor;
    protected y mClickListener;
    private boolean mEnable;
    private l3 mHrefInfo;
    private int mLinkColor;
    private String mSessionId;
    private y0 mSpanClickCallback;
    private WeakReference<View> mViewRef;
    private boolean needDealOverflowOffset;
    private int position;
    private Object tag;
    private Context uiContext;

    public x0() {
        this.isPressed = false;
        this.mClickListener = null;
        this.mHrefInfo = null;
        this.mEnable = true;
        this.mViewRef = null;
        this.uiContext = null;
        this.tag = null;
        this.needDealOverflowOffset = true;
    }

    public int getBgColor() {
        return this.mBgColor;
    }

    public l3 getHrefInfo() {
        return this.mHrefInfo;
    }

    public boolean getNeedDealOverflowOffset() {
        return this.needDealOverflowOffset;
    }

    public boolean getPress() {
        return this.isPressed;
    }

    public Object getTag() {
        return this.tag;
    }

    public int getType() {
        l3 l3Var = this.mHrefInfo;
        if (l3Var == null) {
            return Integer.MAX_VALUE;
        }
        return l3Var.f426039d;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.mClickListener;
        if (yVar != null && this.mHrefInfo != null && this.mEnable) {
            Context context = this.uiContext;
            if (context == null) {
                context = view.getContext();
            }
            yVar.f180847a = context;
            this.mClickListener.a(view, this.mHrefInfo);
            this.mClickListener.f180847a = null;
            y0 y0Var = this.mSpanClickCallback;
            if (y0Var != null && view != null) {
                String str = this.mHrefInfo.f426038c;
                WebViewDownloadUI$$a webViewDownloadUI$$a = (WebViewDownloadUI$$a) y0Var;
                webViewDownloadUI$$a.getClass();
                List list = WebViewDownloadUI.K;
                WebViewDownloadUI webViewDownloadUI = webViewDownloadUI$$a.f173712a;
                webViewDownloadUI.getClass();
                if (!x8.K0(str) && str.equals(webViewDownloadUI$$a.f173713b)) {
                    webViewDownloadUI.O6(3);
                } else if (!x8.K0(str) && str.equals(webViewDownloadUI$$a.f173714c)) {
                    webViewDownloadUI.O6(4);
                }
            }
        }
        a aVar = this.mAdTagClickCallback;
        if (aVar != null) {
            aVar.a(this.position, this.mAdTagClickScene);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    public void setAdTagClickCallback(a aVar, int i16) {
        this.mAdTagClickCallback = aVar;
        this.position = i16;
    }

    public void setAdTagClickScene(int i16) {
        this.mAdTagClickScene = i16;
    }

    public void setColor(int i16, int i17) {
        this.mLinkColor = i16;
        this.mBgColor = i17;
    }

    public void setColorConfig(int i16) {
        Context context = a3.f181960a;
        if (i16 == 1) {
            setColor(context.getResources().getColor(R.color.hx), context.getResources().getColor(R.color.BW_0_Alpha_0_1));
            return;
        }
        if (i16 == 2) {
            setColor(context.getResources().getColor(R.color.fp), context.getResources().getColor(R.color.a61));
            return;
        }
        if (i16 == 3) {
            setColor(context.getResources().getColor(R.color.a69), context.getResources().getColor(R.color.a61));
        } else if (i16 == 4) {
            setColor(context.getResources().getColor(R.color.hw), context.getResources().getColor(R.color.BW_0_Alpha_0_1));
        } else {
            if (i16 != 5) {
                return;
            }
            setColor(context.getResources().getColor(R.color.a30), context.getResources().getColor(R.color.a61));
        }
    }

    public void setContext(Context context) {
        this.uiContext = context;
        y yVar = this.mClickListener;
        if (yVar != null) {
            yVar.f180847a = context;
        }
    }

    public void setEnable(boolean z16) {
        this.mEnable = z16;
    }

    public void setIsPressed(boolean z16) {
        this.isPressed = z16;
    }

    public void setNeedDealOverflowOffset(boolean z16) {
        this.needDealOverflowOffset = z16;
    }

    public void setSessionId(String str) {
        this.mSessionId = str;
        y yVar = this.mClickListener;
        if (yVar != null) {
            yVar.f180848b = str;
        }
    }

    public void setSpanClickCallback(y0 y0Var) {
        this.mSpanClickCallback = y0Var;
    }

    public void setTag(Object obj) {
        this.tag = obj;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m2.g();
        super.updateDrawState(textPaint);
        textPaint.setColor(this.mLinkColor);
        textPaint.setUnderlineText(false);
        textPaint.linkColor = this.mLinkColor;
        if (getPress()) {
            textPaint.bgColor = this.mBgColor;
        } else {
            textPaint.bgColor = 0;
        }
    }

    public x0(int i16, l3 l3Var) {
        int i17;
        int i18 = 0;
        this.isPressed = false;
        this.mClickListener = null;
        this.mHrefInfo = null;
        this.mEnable = true;
        this.mViewRef = null;
        this.uiContext = null;
        this.tag = null;
        this.needDealOverflowOffset = true;
        if (l3Var != null) {
            i18 = l3Var.f426046k;
            i17 = l3Var.f426047l;
        } else {
            i17 = 0;
        }
        if (i18 == 0 && i17 == 0) {
            setColorConfig(i16);
        } else {
            setColor(i18, i17);
        }
        this.mClickListener = new y();
        this.mHrefInfo = l3Var;
    }

    public x0(int i16, int i17) {
        this.isPressed = false;
        this.mClickListener = null;
        this.mHrefInfo = null;
        this.mEnable = true;
        this.mViewRef = null;
        this.uiContext = null;
        this.tag = null;
        this.needDealOverflowOffset = true;
        setColor(i16, i17);
        this.mClickListener = new y();
    }
}
