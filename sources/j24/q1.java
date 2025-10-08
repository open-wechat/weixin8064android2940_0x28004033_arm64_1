package j24;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class q1 {

    /* renamed from: a */
    public final z14.h f276403a;

    /* renamed from: b */
    public int f276404b;

    /* renamed from: c */
    public final String f276405c;

    public q1(int i16, int i17, z14.h item, int i18, int i19) {
        String strB;
        kotlin.jvm.internal.o.g(item, "item");
        this.f276403a = item;
        this.f276404b = i18;
        String str = item.f441080f.f413919f;
        int i26 = item.f441077c;
        if (str == null) {
            strB = "story_local_video_" + i26;
        } else {
            strB = hu0.x1.b("storyvideo", i26, "story", str);
        }
        strB = x8.K0(strB) ? null : strB;
        this.f276405c = strB == null ? "" : strB;
    }

    public /* synthetic */ q1(int i16, int i17, z14.h hVar, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        this(i16, i17, hVar, (i26 & 8) != 0 ? 0 : i18, (i26 & 16) != 0 ? 1 : i19);
    }
}
