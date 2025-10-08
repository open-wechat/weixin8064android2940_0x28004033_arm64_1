package com.tencent.mm.plugin.textstatus.convert.topic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity;
import com.tencent.mm.plugin.textstatus.ui.l3;
import com.tencent.mm.plugin.textstatus.ui.lc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import s44.r1;

/* loaded from: classes10.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f163447d;

    /* renamed from: e */
    public final /* synthetic */ d f163448e;

    /* renamed from: f */
    public final /* synthetic */ View f163449f;

    /* renamed from: g */
    public final /* synthetic */ u f163450g;

    public t(s0 s0Var, d dVar, View view, u uVar) {
        this.f163447d = s0Var;
        this.f163448e = dVar;
        this.f163449f = view;
        this.f163450g = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        int i16;
        int i17;
        Activity activity;
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SquareSameTopicFriendItemConvert$onBindViewHolder$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = TextStatusCardFeedsActivity.f163539p;
        Context context = this.f163447d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d dVar = this.f163448e;
        String str = dVar.f163361e;
        u uVar = this.f163450g;
        Context context2 = uVar.f163457n;
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lc lcVar = (lc) zVar.a((AppCompatActivity) context2).a(lc.class);
        StringBuilder sb6 = new StringBuilder("[getLikeList] likeList = ");
        ArrayList arrayList2 = lcVar.f164140d;
        sb6.append(arrayList2);
        String string = sb6.toString();
        int i18 = uk.b.f373543a;
        m2.j("MicroMsg.TextStatusLikeUIC", string, null);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((String) it.next());
        }
        l3Var.a(context, str);
        Intent intent = new Intent(context, (Class<?>) TextStatusCardFeedsActivity.class);
        intent.putExtra("KEY_USER_NAME", str);
        intent.putExtra("KEY_FROM_SCENE", "SCENE_DEFAULT");
        if (!r1.j() || (view2 = this.f163449f) == null) {
            i16 = -1;
            i17 = -1;
        } else {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            i16 = iArr[0];
            i17 = iArr[1];
        }
        intent.putExtra("KEY_START_CARD_ANIM_X_OFFSET", i16);
        intent.putExtra("KEY_START_CARD_ANIM_Y_OFFSET", i17);
        intent.putExtra("KEY_LIKE_LIST_STATUS_ID", arrayList3);
        intent.putExtra("KEY_EXIT_CARD_ANIM_STYLE", "VALUE_EXIT_CARD_ANIM_CARD_STYLE");
        boolean z16 = context instanceof Activity;
        Activity activity2 = z16 ? (Activity) context : null;
        if (activity2 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(1002);
            arrayList4.add(intent);
            Collections.reverse(arrayList4);
            ie0.a.k(activity2, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$Companion", "startForResult", "(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;Ljava/util/ArrayList;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        if (i16 == -1 || i17 == -1) {
            activity = z16 ? (Activity) context : null;
            if (activity != null) {
                activity.overridePendingTransition(R.anim.df, R.anim.p);
            }
        } else {
            activity = z16 ? (Activity) context : null;
            if (activity != null) {
                activity.overridePendingTransition(0, 0);
            }
        }
        f64.o.g(f64.o.f226133a, uVar.f163457n, 30L, null, dVar.f163363g, 0L, 0L, 0L, 0L, null, null, 12L, 1012, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/SquareSameTopicFriendItemConvert$onBindViewHolder$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
