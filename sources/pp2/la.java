package pp2;

import android.widget.ImageView;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;

/* loaded from: classes.dex */
public interface la {
    static /* synthetic */ void a(la laVar, ImageView imageView, FinderAuthInfo finderAuthInfo, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAuthIcon");
        }
        if ((i17 & 4) != 0) {
            i16 = 1;
        }
        ((b32.g1) laVar).b(imageView, finderAuthInfo, i16);
    }
}
