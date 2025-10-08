package g1;

import f1.a3;
import w2.n1;

/* loaded from: classes12.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.m implements di5.l {
    public q(Object obj) {
        super(1, obj, a3.class, "getParagraphBoundary", "getParagraphBoundary(Ljava/lang/CharSequence;I)J", 1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CharSequence charSequence = (CharSequence) this.receiver;
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        int i16 = iIntValue - 1;
        while (true) {
            if (i16 <= 0) {
                i16 = 0;
                break;
            }
            int i17 = i16 - 1;
            if (charSequence.charAt(i17) == '\n') {
                break;
            }
            i16 = i17;
        }
        return new w2.m1(n1.a(i16, a3.a(charSequence, iIntValue)));
    }
}
