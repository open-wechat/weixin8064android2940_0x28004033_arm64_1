package tw3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.ui.FinderHotWordFeedUI;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import pp2.ea;
import pp2.f5;

/* loaded from: classes4.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f367543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f367545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f367546g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, int i16, int i17, f0 f0Var) {
        super(1);
        this.f367543d = j16;
        this.f367544e = i16;
        this.f367545f = i17;
        this.f367546g = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2");
        String keyword = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2");
        o.g(keyword, "keyword");
        m2.j("MicroMsg.SnsKeywordMatcher", "click keyword:".concat(keyword), null);
        ea eaVar = (ea) m.a().get(keyword);
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 9);
        intent.putExtra("key_hot_word", keyword);
        intent.putExtra("key_jump_scene", 0);
        intent.putExtra("key_pass_by_info", eaVar != null ? eaVar.f329435e : null);
        ((w6) ((f5) n0.c(f5.class))).Rb(4, 17, 115, intent);
        ((f5) n0.c(f5.class)).getClass();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        if (((w6) ((f5) n0.c(f5.class))).xg()) {
            ((j0) n0.c(j0.class)).getClass();
            Intent intent2 = context instanceof Activity ? null : intent;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClass(context, FinderHotWordFeedUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterHotWordFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterHotWordFeedUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            ((j0) n0.c(j0.class)).qh(context);
        }
        l4.xd().post(new e(this.f367543d, this.f367544e, keyword, this.f367545f, this.f367546g));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$buildKeywordSpan$2");
        return f0Var;
    }
}
