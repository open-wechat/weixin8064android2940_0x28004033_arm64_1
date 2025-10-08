package ci3;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import b45.d0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ds2.b0;
import ds2.r;
import tw4.t4;
import vz1.d4;

/* loaded from: classes3.dex */
public class f implements t4 {

    /* renamed from: d */
    public final /* synthetic */ Context f23907d;

    /* renamed from: e */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f23908e;

    /* renamed from: f */
    public final /* synthetic */ g f23909f;

    public f(g gVar, Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        this.f23909f = gVar;
        this.f23907d = context;
        this.f23908e = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = this.f23908e;
        g gVar = this.f23909f;
        Context context = this.f23907d;
        if (i16 == 0) {
            String str = captureDataManager$CaptureVideoNormalModel.f146448f;
            gVar.f23910d = str;
            ((b0) n0.c(b0.class)).getClass();
            ey4.a aVar = new ey4.a();
            aVar.s(str);
            b0 b0Var = (b0) n0.c(b0.class);
            r rVarA = r.a(1);
            rVarA.f215819d.f215830a = 9;
            ((d0) b0Var).da(context, aVar, rVarA);
            return;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                ((m70.g) ((n70.b0) n0.c(n70.b0.class))).ma(context, new d(this), new e(this));
                return;
            }
            return;
        }
        String str2 = captureDataManager$CaptureVideoNormalModel.f146448f;
        gVar.getClass();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((y1) ((d4) n0.c(d4.class))).getClass();
        x1.g(doFavoriteEvent, 2, str2);
        doFavoriteEvent.f51437g.f212569m = 44;
        doFavoriteEvent.e();
        m2.j("MicroMsg.MMRecordUI", "[doFavInMM] path:%s", str2);
        co.a.makeText(a3.f181960a, context.getResources().getString(R.string.c9o), 1).show();
        ((Activity) context).finish();
    }
}
