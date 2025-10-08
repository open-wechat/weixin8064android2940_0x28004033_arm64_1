package hg3;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import java.util.ArrayList;
import oh5.f0;
import wq4.t5;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileDataFetcher f261493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(BizProfileDataFetcher bizProfileDataFetcher) {
        super(1);
        this.f261493d = bizProfileDataFetcher;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<t5> cacheMsgs = (ArrayList) obj;
        kotlin.jvm.internal.o.g(cacheMsgs, "cacheMsgs");
        BizProfileDataFetcher bizProfileDataFetcher = this.f261493d;
        if (bizProfileDataFetcher.f145193h) {
            ArrayList arrayList = new ArrayList();
            for (t5 t5Var : cacheMsgs) {
                arrayList.add(new h(t5Var.f410501d, bizProfileDataFetcher.a(t5Var.f410502e.f411335d)));
            }
            bizProfileDataFetcher.f145199q.setValue(new g(arrayList));
        }
        return f0.f319900a;
    }
}
