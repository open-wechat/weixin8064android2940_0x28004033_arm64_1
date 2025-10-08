package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.record.ui.d0;
import com.tencent.mm.plugin.record.ui.e0;
import com.tencent.mm.plugin.record.ui.f0;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import dl.ba;
import dl.ca;
import java.util.HashMap;
import java.util.Map;
import oh3.g2;
import oh3.t1;
import vz1.d2;
import wq4.zk0;

/* loaded from: classes7.dex */
public class t implements f0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f146358c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public e0 f146359a;

    /* renamed from: b, reason: collision with root package name */
    public final View.OnClickListener f146360b = new s(this);

    public t(e0 e0Var) {
        this.f146359a = e0Var;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public View a(Context context) {
        View viewInflate = View.inflate(context, R.layout.f45394cd1, null);
        ((com.tencent.mm.plugin.sight.decode.model.a) viewInflate.findViewById(R.id.h88)).setDrawableWidth(is4.a.b(context, 260));
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void b(View view, int i16, rh3.b bVar, Object obj) {
        int i17;
        view.setTag(bVar);
        view.setOnClickListener(this.f146360b);
        com.tencent.mm.plugin.sight.decode.model.a aVar = (com.tencent.mm.plugin.sight.decode.model.a) view.findViewById(R.id.h88);
        ImageView imageView = (ImageView) view.findViewById(R.id.nhn);
        MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) view.findViewById(R.id.lbi);
        aVar.setPosition(i16);
        rh3.c cVar = (rh3.c) bVar;
        e0 e0Var = this.f146359a;
        Map map = f146358c;
        d0 d0Var = new d0();
        zk0 zk0Var = cVar.f345980a;
        d0Var.f146151a = zk0Var;
        int i18 = cVar.f345984e;
        if (i18 == 0) {
            long j16 = cVar.f345982c;
            d0Var.f146152b = j16;
            String str = cVar.f345990k;
            d0Var.f146153c = str;
            if (g2.K(zk0Var, str, j16)) {
                imageView.setVisibility(8);
                mMPinProgressBtn.setVisibility(8);
                String strT = g2.t(cVar.f345980a, cVar.f345990k, cVar.f345982c, 1);
                if (!strT.equals(aVar.getVideoPath())) {
                    aVar.setThumbBmp(e0Var.a(d0Var));
                }
                aVar.c(strT, false, 0);
                return;
            }
            mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) n0.c(mh3.q.class))).Ia()).O0(g2.y(cVar.f345980a.T, cVar.f345990k, cVar.f345982c, true));
            if (yVarO0 == null || 2 == (i17 = yVarO0.field_status)) {
                imageView.setImageResource(R.raw.shortvideo_play_btn);
            } else if (3 == i17 || 4 == i17) {
                imageView.setImageResource(R.drawable.brn);
            } else {
                if (i17 == 0 || 1 == i17) {
                    imageView.setVisibility(8);
                    mMPinProgressBtn.setVisibility(0);
                    mMPinProgressBtn.setProgress((int) ((yVarO0.field_offset / Math.max(1, yVarO0.field_totalLen)) * 100.0f));
                    SightPlayImageView sightPlayImageView = (SightPlayImageView) aVar;
                    sightPlayImageView.o();
                    sightPlayImageView.setThumbBmp(e0Var.a(d0Var));
                    return;
                }
                imageView.setImageResource(R.raw.shortvideo_play_btn);
            }
            imageView.setVisibility(0);
            mMPinProgressBtn.setVisibility(8);
            SightPlayImageView sightPlayImageView2 = (SightPlayImageView) aVar;
            sightPlayImageView2.o();
            sightPlayImageView2.setThumbBmp(e0Var.a(d0Var));
            return;
        }
        if (i18 == 1) {
            ((HashMap) map).put(zk0Var.T, view);
            d0Var.f146152b = cVar.f345981b.field_localId;
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 14;
            baVar.f212395f = cVar.f345980a;
            favoriteOperationEvent.e();
            boolean zP0 = cVar.f345981b.P0();
            ca caVar = favoriteOperationEvent.f51592h;
            if (!zP0 && caVar.f212472a != 1) {
                d2 d2Var = cVar.f345981b;
                if ((d2Var.field_itemStatus == 8) || d2Var.S0()) {
                    imageView.setImageResource(R.raw.shortvideo_play_btn);
                } else {
                    if (cVar.f345981b.Q0()) {
                        imageView.setVisibility(8);
                        mMPinProgressBtn.setVisibility(0);
                        mMPinProgressBtn.a();
                        SightPlayImageView sightPlayImageView3 = (SightPlayImageView) aVar;
                        sightPlayImageView3.o();
                        sightPlayImageView3.setThumbBmp(e0Var.a(d0Var));
                        return;
                    }
                    m2.s("MicroMsg.SightRecordData", "other status, not done, downloading, uploading, downloadfail, uploadfail", null);
                    imageView.setImageResource(R.raw.shortvideo_play_btn);
                }
            } else {
                if (caVar.f212472a == 1) {
                    imageView.setVisibility(8);
                    mMPinProgressBtn.setVisibility(8);
                    baVar.f212390a = 2;
                    favoriteOperationEvent.e();
                    String str2 = caVar.f212474c;
                    if (x8.K0(str2)) {
                        m2.s("MicroMsg.SightRecordData", "videoPath is null!", null);
                        return;
                    }
                    if (!str2.equals(aVar.getVideoPath())) {
                        aVar.setThumbBmp(e0Var.a(d0Var));
                    }
                    aVar.c(str2, false, 0);
                    return;
                }
                if (x8.K0(cVar.f345980a.f416107s)) {
                    imageView.setImageResource(R.drawable.brn);
                } else {
                    m2.s("MicroMsg.SightRecordData", "? info is done, source file not exist, cdn data url is not null", null);
                    imageView.setImageResource(R.raw.shortvideo_play_btn);
                }
            }
            imageView.setVisibility(0);
            mMPinProgressBtn.setVisibility(8);
            SightPlayImageView sightPlayImageView4 = (SightPlayImageView) aVar;
            sightPlayImageView4.o();
            sightPlayImageView4.setThumbBmp(e0Var.a(d0Var));
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void destroy() {
        this.f146359a = null;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void pause() {
    }
}
