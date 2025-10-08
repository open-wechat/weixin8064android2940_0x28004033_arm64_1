package sb2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final g f354488d = new g();

    public g() {
        super(5);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws Exception {
        FinderLiveFoldTextView tv5 = (FinderLiveFoldTextView) obj;
        CharSequence content = (CharSequence) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((Number) obj4).intValue();
        ((Boolean) obj5).booleanValue();
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(content, "content");
        h hVar = k.f354506i;
        tv5.b((com.tencent.mm.pluginsdk.ui.span.d0) f.f354479d.invoke(content, Integer.valueOf(iIntValue)));
        return oh5.f0.f319900a;
    }
}
