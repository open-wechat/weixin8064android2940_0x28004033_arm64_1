package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.appusage.s6;
import com.tencent.mm.plugin.gif.MMAnimateView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.gh0;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f84850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f84851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f84852f;

    public g(h hVar, Bitmap bitmap, byte[] bArr) {
        this.f84852f = hVar;
        this.f84850d = bitmap;
        this.f84851e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f84852f;
        m mVar = hVar.f84857c;
        gh0 gh0Var = hVar.f84855a;
        s6 s6Var = hVar.f84856b;
        boolean z16 = mVar.f84891h.getVisibility() != 0;
        int iOrdinal = s6Var.ordinal();
        MMAnimateView mMAnimateView = mVar.f84893m;
        if (iOrdinal == 0) {
            View view = mVar.f84891h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mMAnimateView.y();
            return;
        }
        ImageView imageView = mVar.f84892i;
        TextView textView = mVar.f84894n;
        if (iOrdinal == 1) {
            if (TextUtils.isEmpty(gh0Var.f399902g)) {
                return;
            }
            View view2 = mVar.f84891h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            textView.setVisibility(0);
            mMAnimateView.setVisibility(8);
            mMAnimateView.y();
            textView.setText(gh0Var.f399902g);
            if (z16) {
                mVar.o();
                return;
            }
            return;
        }
        Bitmap bitmap = this.f84850d;
        if (iOrdinal == 2) {
            if (bitmap == null || TextUtils.isEmpty(gh0Var.f399902g)) {
                return;
            }
            View view3 = mVar.f84891h;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(0);
            textView.setVisibility(0);
            mMAnimateView.setVisibility(8);
            imageView.setImageBitmap(bitmap);
            textView.setText(gh0Var.f399902g);
            mMAnimateView.y();
            if (z16) {
                mVar.o();
                return;
            }
            return;
        }
        byte[] bArr = this.f84851e;
        if (iOrdinal != 3) {
            if (iOrdinal != 4 || bArr == null || bArr.length == 0 || TextUtils.isEmpty(gh0Var.f399902g)) {
                return;
            }
            View view4 = mVar.f84891h;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            textView.setVisibility(0);
            mMAnimateView.setVisibility(0);
            textView.setText(gh0Var.f399902g);
            mMAnimateView.u(bArr, "");
            mMAnimateView.x();
            if (z16) {
                mVar.o();
                return;
            }
            return;
        }
        if (bitmap == null || bArr == null || bArr.length == 0 || TextUtils.isEmpty(gh0Var.f399902g)) {
            return;
        }
        View view5 = mVar.f84891h;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "innerShowShowCaseView", "(Lcom/tencent/mm/protocal/protobuf/EntranceInfo;Lcom/tencent/mm/plugin/appbrand/appusage/WxaDesktopHeaderEntranceLogic$ShowCaseType;Landroid/graphics/Bitmap;[B)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(0);
        textView.setVisibility(0);
        mMAnimateView.setVisibility(0);
        imageView.setImageBitmap(bitmap);
        textView.setText(gh0Var.f399902g);
        mMAnimateView.u(bArr, "");
        mMAnimateView.x();
        if (z16) {
            mVar.o();
        }
    }
}
