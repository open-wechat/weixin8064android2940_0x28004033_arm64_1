package com.tencent.mm.dynamicbackground.model;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;
import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import jp.a;
import jp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.q;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/dynamicbackground/model/DefaultDynamicBgServiceImpl;", "Ljp/c;", "", "isEnableNativeDynamicBackground", "enable", "Loh5/f0;", "setEnableNativeDynamicBackground", "Landroid/content/Context;", "context", "Landroid/graphics/Point;", "getDisplayRealSize", "loadDynamicBgLibrary", "willCrash", "markWillCrash", "onInitCrash", "onInitStart", "onInitEnd", "isInitCrash", "needMarkDrawPoint", "markDrawStartPoint", "markDrawEndPoint", "", "getSleepTimeInMsPerFrame", "isEnable", "Z", "<init>", "()V", "Companion", "jp/a", "dynamicbg_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class DefaultDynamicBgServiceImpl implements c {
    public static final a Companion = new a(null);
    private static final String TAG = "MicroMsg.DefaultDynamicBgServiceImpl";
    private byte _hellAccFlag_;
    private boolean isEnable = true;

    @Override // jp.c
    public Point getDisplayRealSize(Context context) {
        o.h(context, "context");
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new q("null cannot be cast to non-null type android.view.WindowManager");
        }
        ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
        return point;
    }

    @Override // jp.c
    public float getSleepTimeInMsPerFrame() {
        return 16.0f;
    }

    @Override // jp.c
    /* renamed from: isEnableNativeDynamicBackground, reason: from getter */
    public boolean getIsEnable() {
        return this.isEnable;
    }

    @Override // jp.b
    public boolean isInitCrash() {
        return false;
    }

    @Override // jp.c
    public void loadDynamicBgLibrary() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dynamicBg");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/dynamicbackground/model/DefaultDynamicBgServiceImpl", "loadDynamicBgLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/dynamicbackground/model/DefaultDynamicBgServiceImpl", "loadDynamicBgLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    @Override // jp.b
    public void markDrawEndPoint() {
    }

    @Override // jp.b
    public void markDrawStartPoint() {
    }

    @Override // jp.b
    public void markWillCrash() {
    }

    @Override // jp.b
    public boolean needMarkDrawPoint() {
        return false;
    }

    @Override // jp.b
    public void onInitCrash() {
    }

    @Override // jp.b
    public void onInitEnd() {
    }

    public void onInitStart() {
    }

    @Override // jp.c
    public void setEnableNativeDynamicBackground(boolean z16) {
        this.isEnable = z16;
    }

    @Override // jp.b
    public boolean willCrash() {
        return false;
    }
}
