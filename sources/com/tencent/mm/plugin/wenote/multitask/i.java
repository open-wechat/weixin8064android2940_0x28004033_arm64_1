package com.tencent.mm.plugin.wenote.multitask;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.jvm.internal.o;
import wq4.dg4;
import wq4.el4;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes6.dex */
public final class i extends h93.h {

    /* renamed from: d */
    public static final h f177939d = new h(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // h93.h
    public void B3(Object obj) {
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        o.g(info, "info");
        o.g(animateData, "animateData");
        r30 r30Var = new r30();
        r30Var.set(0, animateData);
        r30Var.set(3, z.f51272c);
        if (view != null) {
            z80.e eVar = (z80.e) n0.c(z80.e.class);
            Context context = view.getContext();
            o.f(context, "getContext(...)");
            dg4 dg4Var = (dg4) ((y80.e) eVar).aa(context, 5);
            r30Var.set(1, dg4Var != null ? dg4Var.getString(0) : null);
        }
        el4 el4Var = new el4();
        try {
            el4Var.parseFrom(info.field_data);
            int integer = el4Var.getInteger(0);
            String string = el4Var.getString(1);
            h hVar = f177939d;
            String field_id = info.field_id;
            o.f(field_id, "field_id");
            if (a3.q()) {
                hVar.a(field_id, r30Var, true, integer, string);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromMultiTask", true);
            bundle.putString("eventData", string);
            bundle.putInt("eventType", integer);
            bundle.putByteArray("commonMultiTaskData", r30Var.toByteArray());
            bundle.putString("multiTaskId", field_id);
            d0.f(z9.f182649a, bundle, g.class);
        } catch (Exception e16) {
            m2.e("MicroMsg.NoteMultiTaskUIC", e16.getMessage(), null);
        }
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 3;
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
