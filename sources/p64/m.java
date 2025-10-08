package p64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f325383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f325384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f325385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i16, List list, String str) {
        super(0);
        this.f325383d = i16;
        this.f325384e = list;
        this.f325385f = str;
    }

    @Override // di5.a
    public Object invoke() {
        List<com.tencent.mm.vfs.x1> list = this.f325384e;
        int i16 = this.f325383d;
        if (i16 == 7) {
            for (com.tencent.mm.vfs.x1 x1Var : list) {
                StringBuilder sb6 = new StringBuilder();
                String str = this.f325385f;
                sb6.append(str);
                sb6.append('/');
                sb6.append(x1Var.f199918b);
                w6.h(sb6.toString());
                m2.j("MicroMsg.TextStatus.PathProvider", "delete file:" + str + ' ' + x1Var.f199918b, null);
            }
        } else {
            for (com.tencent.mm.vfs.x1 x1Var2 : list) {
                if ((i16 & 1) > 0) {
                    String relPath = x1Var2.f199917a;
                    kotlin.jvm.internal.o.f(relPath, "relPath");
                    if (wk5.n0.y(relPath, "thumb", false)) {
                        String str2 = x1Var2.f199917a;
                        w6.h(str2);
                        m2.j("MicroMsg.TextStatus.PathProvider", "delete thumb path:" + str2, null);
                    }
                }
                if ((i16 & 2) > 0) {
                    String relPath2 = x1Var2.f199917a;
                    kotlin.jvm.internal.o.f(relPath2, "relPath");
                    if (wk5.n0.y(relPath2, "image", false)) {
                        String str3 = x1Var2.f199917a;
                        w6.h(str3);
                        m2.j("MicroMsg.TextStatus.PathProvider", "delete image path:" + str3, null);
                    }
                }
                if ((i16 & 4) > 0) {
                    String relPath3 = x1Var2.f199917a;
                    kotlin.jvm.internal.o.f(relPath3, "relPath");
                    if (wk5.n0.y(relPath3, "video", false)) {
                        String str4 = x1Var2.f199917a;
                        w6.h(str4);
                        m2.j("MicroMsg.TextStatus.PathProvider", "delete video path:" + str4, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
