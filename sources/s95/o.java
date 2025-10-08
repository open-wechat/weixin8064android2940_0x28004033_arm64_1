package s95;

import android.content.Context;
import de4.t;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public interface o extends bv4.m {
    static /* synthetic */ void Rc(o oVar, Context context, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchPage");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        oVar.Lf(context, z16);
    }

    void Ag(t tVar);

    void B0();

    void B2();

    boolean E8();

    void Ea();

    boolean Kc();

    void Lc();

    void Lf(Context context, boolean z16);

    void Lg();

    void M3(String str, ArrayList arrayList, boolean z16);

    Object O3(Continuation continuation);

    boolean P2();

    void Pe();

    void Pg(String str, boolean z16, int i16, long j16, long j17, long j18, int i17);

    void S();

    void U9();

    void V0();

    void Wf(String str, String str2, long j16);

    void Wg(String str, boolean z16);

    boolean X0();

    boolean a1();

    void a2(int i16);

    void bg(int i16);

    void c6(int i16);

    void d2(Context context, di5.l lVar);

    boolean f9(String str, boolean z16);

    Object fh(Continuation continuation);

    void h5(boolean z16);

    void hd();

    void jb(TextureRegistry textureRegistry);

    void jc();

    void k2();

    boolean kc();

    void n1();

    void qa(String str, t tVar);

    void s6(boolean z16);

    void showFinishCallFloatCard(String str);

    void stopContinuousTask();

    boolean u1();

    void u2(long j16, long j17, long j18);

    void v4(ActivityPluginBinding activityPluginBinding);

    boolean x4();

    void x5(String str, String str2, long j16, String str3, de4.b bVar);

    void yh(Context context, int i16, t tVar, long j16, long j17, String str, ArrayList arrayList, boolean z16);

    void zd(boolean z16);
}
