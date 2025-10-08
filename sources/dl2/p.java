package dl2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.dialog.r3;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f214861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f214862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f214863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r3 r3Var, BaseFinderFeed baseFinderFeed, di5.l lVar) {
        super(1);
        this.f214861d = r3Var;
        this.f214862e = baseFinderFeed;
        this.f214863f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        r3 r3Var = this.f214861d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        BaseFinderFeed baseFinderFeed = this.f214862e;
        if (baseFinderFeed.w0()) {
            t.f214868a.d(baseFinderFeed, true);
        }
        di5.l lVar = this.f214863f;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
