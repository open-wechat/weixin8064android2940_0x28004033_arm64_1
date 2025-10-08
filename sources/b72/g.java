package b72;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;
import qo4.o1;
import xp4.j1;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f12884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f12887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i1 i1Var, String str, AnchorMilestoneShareView anchorMilestoneShareView, di5.p pVar) {
        super(1);
        this.f12884d = i1Var;
        this.f12885e = str;
        this.f12886f = anchorMilestoneShareView;
        this.f12887g = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapS0;
        String str = (String) obj;
        this.f12884d.t();
        int i16 = AnchorMilestoneShareView.f105707t;
        String str2 = this.f12885e;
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
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12886f;
        ((j1) o1Var).ma(anchorMilestoneShareView.getContext(), str, bitmap, anchorMilestoneShareView.getContext().getString(R.string.f46523ya), 3, new f(str, anchorMilestoneShareView, str2, this.f12887g)).show();
        return f0.f319900a;
    }
}
