package ls0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class n7 extends RuntimeException {
    public n7(MJError mJError) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mJError != null ? mJError.f29625ec : null);
        sb6.append(' ');
        sb6.append(mJError != null ? mJError.message : null);
        super(sb6.toString());
    }
}
