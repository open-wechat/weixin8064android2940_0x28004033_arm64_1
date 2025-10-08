package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import android.content.Intent;
import java.util.Map;
import pp2.ca;
import pp2.f5;
import pp2.m9;
import wq4.um2;

@cv4.b
/* loaded from: classes4.dex */
public final class o4 extends bv4.w implements ca {
    public boolean aa(Context context, String prefix, Map values, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(values, "values");
        um2 um2VarR = pp2.h4.r(prefix, values);
        if (um2VarR == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("key_context_id", str);
        intent.putExtra("report_scene", 11);
        intent.putExtra("from_user", nt0.w1.s());
        intent.putExtra("feed_object_id", ah0.v.Y(um2VarR.getString(0)));
        intent.putExtra("feed_object_nonceId", um2VarR.getString(8));
        intent.putExtra("key_comment_scene", 25);
        intent.putExtra("key_reuqest_scene", 3);
        ((f5) bv4.n0.c(f5.class)).getClass();
        m9.c(b32.a1.f11528a, context, intent, false, 4, null);
        return true;
    }
}
