package n74;

import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j74.e f309297e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(TingCommentFooter tingCommentFooter, j74.e eVar) {
        super(1);
        this.f309296d = tingCommentFooter;
        this.f309297e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        TingCommentFooter tingCommentFooter = this.f309296d;
        if (iIntValue != tingCommentFooter.getScene()) {
            TingCommentFooter.c(tingCommentFooter);
        }
        this.f309297e.b();
        return f0.f319900a;
    }
}
