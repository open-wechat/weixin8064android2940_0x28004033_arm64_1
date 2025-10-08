package jc2;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.live.multistream.panel.preview.MultiStreamPreviewView;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.jvm.internal.o;
import md2.j4;
import mz.m;
import nz.q;
import org.json.JSONException;
import ph5.n0;
import qb2.nc;
import wq4.jp1;
import wq4.rz3;
import wq4.xz3;
import xh0.t;
import xh0.w;
import yc2.p0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class k extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiStreamPreviewView f279116d;

    public k(MultiStreamPreviewView multiStreamPreviewView) {
        this.f279116d = multiStreamPreviewView;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) throws JSONException {
        jp1 jp1Var;
        super.onPlayEvent(i16, bundle);
        MultiStreamPreviewView multiStreamPreviewView = this.f279116d;
        w wVar = multiStreamPreviewView.f105878d;
        if (wVar != null && ((t) wVar).u()) {
            if (i16 == -2301) {
                System.out.print((Object) ("onPlayEvent PLAY_ERR_NET_DISCONNECT, non_network:" + (w4.i(multiStreamPreviewView.getContext()) == -1)));
                w wVar2 = multiStreamPreviewView.f105878d;
                if (wVar2 != null) {
                    w.s(wVar2, false, false, false, 6, null);
                    return;
                }
                return;
            }
            if (i16 == 2001) {
                System.out.print((Object) "onPlayEvent ".concat(i16 == 2004 ? "PLAY_EVT_PLAY_BEGIN" : "PLAY_EVT_CONNECT_SUCC"));
                return;
            }
            if (i16 != 2003) {
                if (i16 != 2103) {
                    return;
                }
                System.out.print((Object) ("onPlayEvent PLAY_WARNING_RECONNECT, non_network:" + (w4.i(multiStreamPreviewView.getContext()) == -1)));
                return;
            }
            hc2.a aVar = multiStreamPreviewView.f105881g;
            if (aVar != null) {
                rz3 rz3Var = aVar.f260517f;
                if (rz3Var != null && rz3Var.V >= rz3Var.W) {
                    ImageView imageView = multiStreamPreviewView.f105880f;
                    if (imageView == null) {
                        o.o("bgView");
                        throw null;
                    }
                    imageView.setVisibility(0);
                } else {
                    ImageView imageView2 = multiStreamPreviewView.f105880f;
                    if (imageView2 == null) {
                        o.o("bgView");
                        throw null;
                    }
                    imageView2.setVisibility(8);
                }
            }
            xz3 xz3Var = (xz3) n0.X(multiStreamPreviewView.getEnterLiveStep());
            long j16 = 0;
            long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
            long jElapsedRealtime = j17 > 0 ? SystemClock.elapsedRealtime() - j17 : 0L;
            w wVar3 = multiStreamPreviewView.f105878d;
            if (wVar3 != null) {
                ((m) ((q) bv4.n0.c(q.class))).getClass();
                String str = ex1.a.f224471n;
                x0 x0Var = (x0) nc.f334681a.i(x0.class);
                if (x0Var != null && (jp1Var = x0Var.f444317q) != null) {
                    j16 = jp1Var.getLong(0);
                }
                long j18 = j16;
                String strValueOf = String.valueOf(((p0) bv4.n0.c(p0.class)).ma(j18));
                w wVar4 = multiStreamPreviewView.f105878d;
                if (wVar4 != null) {
                    o.d(str);
                    ((t) wVar4).e(str, strValueOf, jElapsedRealtime);
                }
                j4 j4Var = j4.f304079a;
                o.d(str);
                j4Var.K(str, j18, strValueOf, jElapsedRealtime, multiStreamPreviewView.getEnterLiveStep(), ((t) wVar3).i(), "MultiStream");
            }
            multiStreamPreviewView.getEnterLiveStep().clear();
        }
    }
}
