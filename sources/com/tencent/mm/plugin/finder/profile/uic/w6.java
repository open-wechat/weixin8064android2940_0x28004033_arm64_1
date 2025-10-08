package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import wq4.ms0;

/* loaded from: classes2.dex */
public final class w6 implements b32.o1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117438d;

    public w6(lb lbVar) {
        this.f117438d = lbVar;
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        lb lbVar = this.f117438d;
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf()) {
            Activity context2 = lbVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag() && cmdItem.getInteger(0) == 106) {
                lbVar.t4("handleCmd", "");
            }
        }
    }
}
