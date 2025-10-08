package com.tencent.mm.plugin.record.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.s3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f146145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f146146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f146147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f146148g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146149h;

    public c2(RecordMsgImageUI recordMsgImageUI, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent, String str, int i16, int i17) {
        this.f146149h = recordMsgImageUI;
        this.f146145d = recogQBarOfImageFileResultEvent;
        this.f146146e = str;
        this.f146147f = i16;
        this.f146148g = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.ShowImageUI", "request deal QBAR string", null);
        RecordMsgImageUI recordMsgImageUI = this.f146149h;
        if (recordMsgImageUI.f146100s.i()) {
            recordMsgImageUI.f146100s.t();
        }
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f146145d;
        if (recogQBarOfImageFileResultEvent == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = recordMsgImageUI;
        s3Var.f214053a = this.f146146e;
        s3Var.f214055c = this.f146147f;
        s3Var.f214057e = 8;
        s3Var.f214061i = 30;
        int selectedItemPosition = recordMsgImageUI.f146093i.getSelectedItemPosition();
        if (-1 == selectedItemPosition) {
            m2.s("MicroMsg.ShowImageUI", "error position", null);
        } else {
            com.tencent.mm.plugin.fav.ui.gallery.c item = recordMsgImageUI.f146094m.getItem(selectedItemPosition);
            if (item != null) {
                s3Var.f214062j = item.f();
                s3Var.f214063k = item.e();
            }
        }
        s3Var.f214056d = this.f146148g;
        s3Var.f214065m = recogQBarOfImageFileResultEvent.f52010g.f212846a;
        s3Var.f214067o = true;
        if (recordMsgImageUI.getIntent() != null) {
            s3Var.f214064l = recordMsgImageUI.getIntent().getBundleExtra("_stat_obj");
        }
        recordMsgImageUI.getClass();
        Bundle bundle = s3Var.f214064l;
        if (bundle == null) {
            m2.j("MicroMsg.ShowImageUI", "addStatInfo4AppBrand, statObj is null", null);
            bundle = new Bundle();
            s3Var.f214064l = bundle;
        }
        m2.j("MicroMsg.ShowImageUI", "addStatInfo4AppBrand, fromScene: %d, chatType: %d", Integer.valueOf(recordMsgImageUI.f146106y), Integer.valueOf(recordMsgImageUI.f146107z));
        if (1 == recordMsgImageUI.f146106y) {
            bundle.putInt("LaunchCodeScene_ScanScene", 4);
        } else {
            bundle.putInt("LaunchCodeScene_ScanScene", 1);
            bundle.putInt("LaunchCodeScene_ChatType", recordMsgImageUI.f146107z);
        }
        recordMsgImageUI.getClass();
        Bundle bundle2 = s3Var.f214064l;
        if (bundle2 == null) {
            m2.j("MicroMsg.ShowImageUI", "addStatInfo4GetA8Key, statObj is null", null);
            bundle2 = new Bundle();
            s3Var.f214064l = bundle2;
        }
        i8 i8VarS1 = sn0.g0.S1(recordMsgImageUI.f146097p, recordMsgImageUI.f146096o);
        if (i8VarS1 != null) {
            bundle2.putLong("serverMsgID", i8VarS1.P0());
            bundle2.putString("msgUsername", i8VarS1.Y1());
        }
        bundle2.putString("geta8key_username", recordMsgImageUI.f146097p);
        bundle2.putInt("KMsgType", 49);
        if (1 == recordMsgImageUI.f146106y) {
            bundle2.putInt("KAppMsgType", 24);
        } else {
            bundle2.putInt("KAppMsgType", 19);
        }
        dealQBarStrEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
