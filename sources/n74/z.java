package n74;

import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import oh5.f0;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j74.e f309328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(TingCommentFooter tingCommentFooter, j74.e eVar) {
        super(1);
        this.f309327d = tingCommentFooter;
        this.f309328e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        TingCommentFooter tingCommentFooter = this.f309327d;
        if (iIntValue != tingCommentFooter.getScene()) {
            TingCommentFooter.c(tingCommentFooter);
        }
        this.f309328e.b();
        return f0.f319900a;
    }
}
