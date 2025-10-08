package qp;

import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconWordListStruct;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f338624d = new j1();

    public j1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        SuggestEmoiconWordListStruct suggestEmoiconWordListStruct = new SuggestEmoiconWordListStruct();
        boolean z16 = x8.f182599a;
        suggestEmoiconWordListStruct.f58093d = System.currentTimeMillis();
        new bq.d().j().K(new eq.l(suggestEmoiconWordListStruct));
        return oh5.f0.f319900a;
    }
}
