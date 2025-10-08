package pq0;

import com.tencent.maas.moviecomposing.segments.CaptionItem;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f329770d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CaptionItem it = (CaptionItem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String text = it.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        return text;
    }
}
