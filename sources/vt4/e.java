package vt4;

import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import dq.z0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f386146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimilarEmojiQueryModel f386147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, SimilarEmojiQueryModel similarEmojiQueryModel) {
        super(0);
        this.f386146d = gVar;
        this.f386147e = similarEmojiQueryModel;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f386146d;
        gVar.getClass();
        SimilarEmojiQueryModel model = this.f386147e;
        o.g(model, "model");
        st4.b bVar = (st4.b) gVar.f386150e;
        if (!bVar.f358963f && bVar.f358966i) {
            a aVar = gVar.f386151f;
            aVar.v(aVar.getItemCount(), new z0(104));
            bVar.a(model, new f(gVar));
        }
        return f0.f319900a;
    }
}
