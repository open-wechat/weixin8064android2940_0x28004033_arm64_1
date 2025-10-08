package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f146300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f146301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f146302f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f146303g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f146304h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f146305i;

    public j(m mVar, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent, Context context, String str, int i16, int i17) {
        this.f146305i = mVar;
        this.f146300d = recogQBarOfImageFileResultEvent;
        this.f146301e = context;
        this.f146302f = str;
        this.f146303g = i16;
        this.f146304h = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.ImageViewWrapper", "request deal QBAR string", null);
        m mVar = this.f146305i;
        if (mVar.f146320c.i()) {
            mVar.f146320c.t();
        }
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f146300d;
        if (recogQBarOfImageFileResultEvent == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        Activity activity = (Activity) this.f146301e;
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activity;
        s3Var.f214053a = this.f146302f;
        s3Var.f214055c = this.f146303g;
        s3Var.f214056d = this.f146304h;
        s3Var.f214061i = 30;
        s3Var.f214065m = recogQBarOfImageFileResultEvent.f52010g.f212846a;
        s3Var.f214067o = true;
        mVar.getClass();
        Bundle bundle = new Bundle();
        s3Var.f214064l = bundle;
        m2.j("MicroMsg.ImageViewWrapper", "addStatInfo4AppBrand, fromScene: %d, chatType: %d", Integer.valueOf(mVar.f146325h), Integer.valueOf(mVar.f146324g));
        if (1 == mVar.f146325h) {
            bundle.putInt("LaunchCodeScene_ScanScene", 4);
        } else {
            bundle.putInt("LaunchCodeScene_ScanScene", 1);
            bundle.putInt("LaunchCodeScene_ChatType", mVar.f146324g);
        }
        dealQBarStrEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
