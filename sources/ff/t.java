package ff;

import com.tencent.rtmp.TXLivePusher;

/* loaded from: classes10.dex */
public interface t extends TXLivePusher.VideoCustomProcessListener {
    void a(s sVar, String str);

    void b(r rVar, String str);

    void clearFilters();

    void f();

    void h(q qVar, float f16);

    boolean isEnabled();

    void j(String str, float f16);

    void k();
}
