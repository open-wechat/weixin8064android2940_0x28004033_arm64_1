package vi2;

import com.tencent.mm.plugin.finder.post.PostMainUIC;
import java.util.Map;

/* loaded from: classes2.dex */
public final class e4 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382225a;

    public e4(PostMainUIC postMainUIC) {
        this.f382225a = postMainUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        wm2.c0 c0Var = this.f382225a.f115621u;
        if (c0Var != null) {
            return ph5.b1.d(new oh5.l("highlight_topic_name", c0Var.f393583p ? c0Var.f393582o : null));
        }
        kotlin.jvm.internal.o.o("highlightTopicWidget");
        throw null;
    }
}
