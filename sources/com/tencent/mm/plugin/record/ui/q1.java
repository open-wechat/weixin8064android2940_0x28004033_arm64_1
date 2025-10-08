package com.tencent.mm.plugin.record.ui;

import b45.u5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.List;
import nt0.u6;

/* loaded from: classes13.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f146245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f146246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f146247f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146248g;

    public q1(RecordMsgImageUI recordMsgImageUI, List list, String str, Runnable runnable) {
        this.f146248g = recordMsgImageUI;
        this.f146245d = list;
        this.f146246e = str;
        this.f146247f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strT;
        for (String str : this.f146245d) {
            u6 u6Var = new u6();
            RecordMsgImageUI recordMsgImageUI = this.f146248g;
            int selectedItemPosition = recordMsgImageUI.f146093i.getSelectedItemPosition();
            if (-1 == selectedItemPosition) {
                strT = null;
                m2.s("MicroMsg.ShowImageUI", "error position", null);
            } else {
                strT = recordMsgImageUI.f146094m.getItem(selectedItemPosition).t();
            }
            u6Var.f314490e = strT;
            u6Var.f314487b = recordMsgImageUI.f146096o;
            u6Var.f314488c = recordMsgImageUI.f146097p;
            p53.z0 z0VarA = p53.s1.a();
            ((u5) z0VarA).ya(recordMsgImageUI.getContext(), str, recordMsgImageUI.f146098q, 0, "", "", u6Var);
            ((u5) p53.s1.a()).ma(this.f146246e, str);
        }
        x3.h(this.f146247f);
    }

    public String toString() {
        return super.toString() + "|onActivityResult";
    }
}
