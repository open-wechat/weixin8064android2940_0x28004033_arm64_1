package no4;

import com.tencent.mm.autogen.mmdata.rpt.InstrumentErrorRptStruct;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f313040d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        InstrumentErrorRptStruct it = (InstrumentErrorRptStruct) obj;
        o.g(it, "it");
        it.k();
        return Boolean.TRUE;
    }
}
