package com.tencent.mm.plugin.profile.half_screen;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.profile.half_screen.desc_image.WrapHalfScreenFragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final l1 f144731a = new l1();

    public final void a(Intent intent, Activity context, String str, Class cls, Integer num, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (cls == null) {
            return;
        }
        String name = cls.getName();
        if (wk5.n0.K(name)) {
            return;
        }
        Intent intent2 = new Intent();
        if (intent != null) {
            intent2.replaceExtras(intent);
        }
        intent2.putStringArrayListExtra("key_intent_action_uic_list", new ArrayList<>());
        String stringExtra = intent2.getStringExtra("Contact_User");
        if (stringExtra == null || wk5.n0.K(stringExtra)) {
            if (!(str == null || wk5.n0.K(str))) {
                intent2.putExtra("Contact_User", str);
            }
        }
        j15.c cVar = new j15.c();
        cVar.d(intent2);
        cVar.f276078a.f276079a = context;
        cVar.a(name);
        if (z16) {
            cVar.b(WrapHalfScreenFragment.class);
        }
        if (num != null) {
            cVar.g(num.intValue());
        } else {
            cVar.f();
        }
    }
}
