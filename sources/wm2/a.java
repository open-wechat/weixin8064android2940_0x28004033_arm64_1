package wm2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.k1;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderExtendActivityView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import vi2.g1;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class a implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f393567d;

    /* renamed from: e, reason: collision with root package name */
    public final int f393568e;

    /* renamed from: f, reason: collision with root package name */
    public Intent f393569f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderExtendActivityView f393570g;

    /* renamed from: h, reason: collision with root package name */
    public final View f393571h;

    public a(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393567d = activity;
        View viewFindViewById = activity.findViewById(R.id.bu6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f393570g = (FinderExtendActivityView) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(R.id.bu5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f393571h = viewFindViewById2;
        b32.h.f11556a.b(np2.c.e(activity));
        this.f393568e = activity.getIntent().getIntExtra("KEY_ACTION_TYPE", 0);
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        b();
    }

    public final sw0 a() {
        String stringExtra;
        Intent intent = this.f393569f;
        if (intent == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        if (!intent.getBooleanExtra("saveActivity", false)) {
            return null;
        }
        sw0 sw0Var = new sw0();
        Intent intent2 = this.f393569f;
        if (intent2 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        sw0Var.set(0, Long.valueOf(intent2.getLongExtra("key_topic_id", 0L)));
        Intent intent3 = this.f393569f;
        if (intent3 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        sw0Var.set(14, Integer.valueOf(intent3.getIntExtra("key_activity_type", 0) != 101 ? 1 : 0));
        FinderContact finderContact = new FinderContact();
        if (sw0Var.getInteger(14) == 0) {
            Context context = this.f393570g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            stringExtra = np2.c.e(context);
        } else {
            Intent intent4 = this.f393569f;
            if (intent4 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            stringExtra = intent4.getStringExtra("key_user_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
        }
        finderContact.setUsername(stringExtra);
        Intent intent5 = this.f393569f;
        if (intent5 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        String stringExtra2 = intent5.getStringExtra("key_nick_name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        finderContact.setNickname(stringExtra2);
        Intent intent6 = this.f393569f;
        if (intent6 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        String stringExtra3 = intent6.getStringExtra("key_avatar_url");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        finderContact.setHeadUrl(stringExtra3);
        sw0Var.set(1, finderContact);
        Intent intent7 = this.f393569f;
        if (intent7 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        String stringExtra4 = intent7.getStringExtra("key_cover_url");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        sw0Var.set(5, stringExtra4);
        Intent intent8 = this.f393569f;
        if (intent8 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        String stringExtra5 = intent8.getStringExtra("key_activity_name");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        sw0Var.set(2, stringExtra5);
        Intent intent9 = this.f393569f;
        if (intent9 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        String stringExtra6 = intent9.getStringExtra("key_activity_desc");
        sw0Var.set(3, stringExtra6 != null ? stringExtra6 : "");
        Intent intent10 = this.f393569f;
        if (intent10 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        sw0Var.set(13, Long.valueOf(intent10.getLongExtra("key_activity_end_time", 0L)));
        Intent intent11 = this.f393569f;
        if (intent11 != null) {
            sw0Var.set(17, Long.valueOf(intent11.getLongExtra("key_activity_display_mask", 0L)));
            return sw0Var;
        }
        kotlin.jvm.internal.o.o("intent");
        throw null;
    }

    public final void b() {
        b32.g gVar = b32.h.f11556a;
        MMActivity mMActivity = this.f393567d;
        s1 s1VarB = gVar.b(np2.c.e(mMActivity));
        FinderExtendActivityView finderExtendActivityView = this.f393570g;
        finderExtendActivityView.setContact(s1VarB);
        g1 g1Var = (g1) d05.z.f207384a.a(mMActivity).a(g1.class);
        int i16 = ((g1Var.F3() || g1Var.D3()) || 1 == this.f393568e) ? 8 : 0;
        finderExtendActivityView.setVisibility(i16);
        View view = this.f393571h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderActivityWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderActivityWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        int intExtra = intent.getIntExtra("key_activity_type", 100);
        Intent intent2 = this.f393569f;
        if (intent2 == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        intent2.putExtra("saveActivity", true);
        FinderExtendActivityView finderExtendActivityView = this.f393570g;
        finderExtendActivityView.b(intent, intExtra);
        Intent intent3 = this.f393569f;
        if (intent3 != null) {
            finderExtendActivityView.setIntentParam(intent3);
        } else {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
    }
}
