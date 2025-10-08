package eb3;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import tw4.u7;
import wq4.k72;

/* loaded from: classes9.dex */
public final class h implements kb3.u {

    /* renamed from: a */
    public int f220095a = -1;

    /* renamed from: b */
    public long f220096b;

    /* renamed from: c */
    public boolean f220097c;

    /* renamed from: d */
    public int f220098d;

    /* renamed from: e */
    public long f220099e;

    /* renamed from: f */
    public q2 f220100f;

    /* renamed from: g */
    public final /* synthetic */ h6 f220101g;

    /* renamed from: h */
    public final /* synthetic */ n f220102h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.c0 f220103i;

    /* renamed from: j */
    public final /* synthetic */ TextView f220104j;

    public h(h6 h6Var, n nVar, kotlin.jvm.internal.c0 c0Var, TextView textView) {
        this.f220101g = h6Var;
        this.f220102h = nVar;
        this.f220103i = c0Var;
        this.f220104j = textView;
    }

    public boolean a(float f16, kb3.v type, int i16) {
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        kotlin.jvm.internal.c0 c0Var = this.f220103i;
        n nVar = this.f220102h;
        if (iOrdinal == 0) {
            ViewGroup viewGroup = nVar.f220118g;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("deleteItemContainer");
                throw null;
            }
            float top = viewGroup.getTop();
            TextView textView = this.f220104j;
            if (f16 >= top) {
                c0Var.f292771d = true;
                textView.setText(is4.a.r(nVar.getActivity(), R.string.h5e));
            } else {
                c0Var.f292771d = false;
                textView.setText(is4.a.r(nVar.getActivity(), R.string.h5d));
            }
        } else if (iOrdinal == 1) {
            ViewGroup viewGroup2 = nVar.f220118g;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("deleteItemContainer");
                throw null;
            }
            viewGroup2.setVisibility(8);
            StringBuilder sb6 = new StringBuilder("size\uff1a");
            MvTracksEditView mvTracksEditView = nVar.f220115d;
            if (mvTracksEditView == null) {
                kotlin.jvm.internal.o.o("tracksEditView");
                throw null;
            }
            sb6.append(mvTracksEditView.getTracks().size());
            sb6.append("\uff0c index: ");
            sb6.append(i16);
            m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", sb6.toString(), null);
            if (c0Var.f292771d) {
                MvTracksEditView mvTracksEditView2 = nVar.f220115d;
                if (mvTracksEditView2 == null) {
                    kotlin.jvm.internal.o.o("tracksEditView");
                    throw null;
                }
                if (mvTracksEditView2.getTracks().size() != 1) {
                    h6 h6Var = this.f220101g;
                    if (i16 == -1) {
                        h6Var.getClass();
                    } else {
                        LinkedList linkedList = h6Var.f142370m;
                        linkedList.remove(i16);
                        h6Var.F3(((x64.f) linkedList.getLast()).f342879o);
                        d74.c cVar = h6Var.f142371n;
                        if (cVar != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : linkedList) {
                                if (((x64.f) obj).f342879o > 0) {
                                    arrayList.add(obj);
                                }
                            }
                            cVar.setMediaList(arrayList);
                        }
                        d74.c cVar2 = h6Var.f142371n;
                        if (cVar2 != null) {
                            ((MultiMediaEffectVideoLayout) cVar2).f();
                        }
                    }
                    LinkedList linkedList2 = nVar.f220119h;
                    if (linkedList2 == null) {
                        kotlin.jvm.internal.o.o("trackList");
                        throw null;
                    }
                    linkedList2.remove(i16);
                    if (nVar.f220119h == null) {
                        kotlin.jvm.internal.o.o("trackList");
                        throw null;
                    }
                    nVar.C3(((k72) r13.getLast()).getInteger(1));
                    nVar.f220121m = true;
                    h6Var.G3(0L);
                    ca3.t.g().a().c(0);
                    MvTracksEditView mvTracksEditView3 = nVar.f220115d;
                    if (mvTracksEditView3 != null) {
                        mvTracksEditView3.c(i16, false);
                        return true;
                    }
                    kotlin.jvm.internal.o.o("tracksEditView");
                    throw null;
                }
                u7.f(nVar.getActivity(), is4.a.r(nVar.getActivity(), R.string.h57), c.f220073a);
            }
        }
        ViewGroup viewGroup3 = nVar.f220118g;
        if (viewGroup3 != null) {
            viewGroup3.getTop();
            return false;
        }
        kotlin.jvm.internal.o.o("deleteItemContainer");
        throw null;
    }

    public final void b(int i16, long j16) {
        this.f220098d = i16;
        this.f220099e = j16;
        q2 q2Var = this.f220100f;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        this.f220100f = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new g(this.f220101g, this, null), 2, null);
    }
}
