package p72;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;
import qo4.o1;
import xp4.j1;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f325621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f325622e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShellView f325623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i1 i1Var, String str, ShellView shellView) {
        super(1);
        this.f325621d = i1Var;
        this.f325622e = str;
        this.f325623f = shellView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapS0;
        String str = (String) obj;
        this.f325621d.t();
        int i16 = ShellView.f105746i;
        String str2 = this.f325622e;
        if (str2 == null || x8.K0(str2)) {
            bitmapS0 = null;
        } else {
            Bitmap bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(str2, 140, 140, is4.a.g(a3.f181960a));
            int orientationInDegree = Exif.fromFile(str2).getOrientationInDegree();
            if (orientationInDegree < 0) {
                orientationInDegree = 0;
            }
            bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapE0, orientationInDegree);
        }
        Bitmap bitmap = bitmapS0;
        o1 o1Var = (o1) n0.c(o1.class);
        ShellView shellView = this.f325623f;
        ((j1) o1Var).ma(shellView.getContext(), str, bitmap, shellView.getContext().getString(R.string.f46523ya), 3, new k(str, shellView, str2)).show();
        return f0.f319900a;
    }
}
