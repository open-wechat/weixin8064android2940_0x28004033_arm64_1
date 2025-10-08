package mh4;

import com.tencent.mm.autogen.mmdata.rpt.WebSearchTemplateStruct;

/* loaded from: classes9.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f305055d;

    public c3(int i16) {
        this.f305055d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        final int[] iArr = {1, 0, 5, 6, 3, 9};
        int i16 = this.f305055d;
        if (i16 == -1) {
            ((ko3.i) ((lo3.e) bv4.n0.c(lo3.e.class))).sa("reportWebSearchTemplate", 24, new lo3.f() { // from class: mh4.c3$$a
                @Override // lo3.f
                public final void a(String str, long j16, long j17) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= iArr.length) {
                            return;
                        }
                        WebSearchTemplateStruct webSearchTemplateStruct = new WebSearchTemplateStruct();
                        int i18 = i17 + 1;
                        webSearchTemplateStruct.f60037d = i18;
                        webSearchTemplateStruct.f60038e = com.tencent.mm.plugin.websearch.o1.a(r4[i17]);
                        webSearchTemplateStruct.k();
                        e3.m(webSearchTemplateStruct);
                        i17 = i18;
                    }
                }
            }, true, false);
            return;
        }
        for (int i17 = 0; i17 < 6; i17++) {
            if (iArr[i17] == i16) {
                WebSearchTemplateStruct webSearchTemplateStruct = new WebSearchTemplateStruct();
                webSearchTemplateStruct.f60037d = i17 + 1;
                webSearchTemplateStruct.f60038e = com.tencent.mm.plugin.websearch.o1.a(iArr[i17]);
                webSearchTemplateStruct.k();
                e3.m(webSearchTemplateStruct);
                return;
            }
        }
    }
}
