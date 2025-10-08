package ha2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dc5.f;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import sf2.f1;
import wq4.jp1;
import xd2.p;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f260235a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f260236b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f260237c;

    /* renamed from: d, reason: collision with root package name */
    public NearbyLivePreviewView f260238d;

    /* renamed from: e, reason: collision with root package name */
    public ga2.b f260239e;

    /* renamed from: f, reason: collision with root package name */
    public NearbyLivePreviewView f260240f;

    /* renamed from: g, reason: collision with root package name */
    public ga2.b f260241g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f260242h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f260243i;

    /* renamed from: j, reason: collision with root package name */
    public final a f260244j;

    public c(Context context, RecyclerView recyclerView, ArrayList dataList) {
        o.g(context, "context");
        o.g(recyclerView, "recyclerView");
        o.g(dataList, "dataList");
        this.f260235a = context;
        this.f260236b = recyclerView;
        this.f260237c = dataList;
        this.f260238d = new NearbyLivePreviewView(context);
        this.f260240f = new NearbyLivePreviewView(context);
        this.f260242h = true;
        this.f260244j = new a(this);
        b();
    }

    public static final void a(c cVar) {
        c75.c cVar2;
        int i16;
        c75.c cVar3;
        int i17;
        if (!cVar.f260242h || !cVar.f260243i) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "skip checkAutoPlay: shouldAutoPlay:" + cVar.f260242h + ", isInit:" + cVar.f260243i, null);
            m2.j("FinderLiveMicAnchorAutoPlayManager", "stopAllPreviewView", null);
            cVar.e(cVar.f260238d, true);
            cVar.e(cVar.f260240f, true);
            return;
        }
        m2.j("FinderLiveMicAnchorAutoPlayManager", "checkAutoPlay start", null);
        RecyclerView recyclerView = cVar.f260236b;
        int height = recyclerView.getHeight() / 2;
        int width = recyclerView.getWidth() / 4;
        int width2 = (recyclerView.getWidth() / 4) * 3;
        float f16 = height;
        View viewJ0 = recyclerView.j0(width, f16);
        Integer numValueOf = viewJ0 != null ? Integer.valueOf(recyclerView.t0(viewJ0)) : null;
        ArrayList arrayList = cVar.f260237c;
        if (numValueOf != null && (numValueOf.intValue() < 0 || numValueOf.intValue() >= arrayList.size())) {
            m2.s("FinderLiveMicAnchorAutoPlayManager", "Checking play left position: " + numValueOf + " in " + arrayList.size() + " items", null);
            return;
        }
        if (numValueOf != null) {
            numValueOf.intValue();
            cVar2 = (c75.c) arrayList.get(numValueOf.intValue());
        } else {
            cVar2 = null;
        }
        ga2.b bVar = cVar2 instanceof ga2.b ? (ga2.b) cVar2 : null;
        if (!(viewJ0 == null)) {
            if (!(numValueOf == null)) {
                if (!(bVar == null) && ((i16 = bVar.f236954e) == 6 || i16 == 9)) {
                    ga2.b bVar2 = cVar.f260241g;
                    if (o.b(bVar.f236964d, bVar2 != null ? bVar2.f236964d : null)) {
                        m2.j("FinderLiveMicAnchorAutoPlayManager", "swapping left and right views due to curConvertDataLeft.finderLiveContact == curPlayConvertDataRight?.finderLiveContact", null);
                        ga2.b bVar3 = cVar.f260241g;
                        cVar.f260241g = cVar.f260239e;
                        cVar.f260239e = bVar3;
                        NearbyLivePreviewView nearbyLivePreviewView = cVar.f260240f;
                        cVar.f260240f = cVar.f260238d;
                        cVar.f260238d = nearbyLivePreviewView;
                    }
                    View viewJ02 = recyclerView.j0(width2, f16);
                    Integer numValueOf2 = viewJ02 != null ? Integer.valueOf(recyclerView.t0(viewJ02)) : null;
                    if (numValueOf2 != null && (numValueOf2.intValue() < 0 || numValueOf2.intValue() >= arrayList.size())) {
                        m2.s("FinderLiveMicAnchorAutoPlayManager", "Checking play right position: " + numValueOf2 + " in " + arrayList.size() + " items", null);
                        return;
                    }
                    if (numValueOf2 != null) {
                        numValueOf2.intValue();
                        cVar3 = (c75.c) arrayList.get(numValueOf2.intValue());
                    } else {
                        cVar3 = null;
                    }
                    ga2.b bVar4 = cVar3 instanceof ga2.b ? (ga2.b) cVar3 : null;
                    if (!(viewJ02 == null)) {
                        if (!(numValueOf2 == null)) {
                            if (!(bVar4 == null) && ((i17 = bVar4.f236954e) == 6 || i17 == 9)) {
                                ga2.b bVar5 = cVar.f260239e;
                                if (o.b(bVar4.f236964d, bVar5 != null ? bVar5.f236964d : null)) {
                                    m2.j("FinderLiveMicAnchorAutoPlayManager", "swapping left and right views due to curConvertDataRight.finderLiveContact == curPlayConvertDataLeft?.finderLiveContact", null);
                                    ga2.b bVar6 = cVar.f260241g;
                                    cVar.f260241g = cVar.f260239e;
                                    cVar.f260239e = bVar6;
                                    NearbyLivePreviewView nearbyLivePreviewView2 = cVar.f260240f;
                                    cVar.f260240f = cVar.f260238d;
                                    cVar.f260238d = nearbyLivePreviewView2;
                                }
                                m2.j("FinderLiveMicAnchorAutoPlayManager", "starting play for both left and right views", null);
                                cVar.d(viewJ0, cVar.f260238d, bVar, true);
                                cVar.d(viewJ02, cVar.f260240f, bVar4, false);
                                return;
                            }
                        }
                    }
                    m2.j("FinderLiveMicAnchorAutoPlayManager", "stop right  data:" + bVar4 + ' ', null);
                    cVar.e(cVar.f260240f, true);
                    cVar.d(viewJ0, cVar.f260238d, bVar, true);
                    return;
                }
            }
        }
        m2.j("FinderLiveMicAnchorAutoPlayManager", "both stop data:" + bVar + " return for view:" + viewJ0, null);
        cVar.e(cVar.f260238d, true);
        cVar.e(cVar.f260240f, true);
    }

    public final void b() {
        m2.j("FinderLiveMicAnchorAutoPlayManager", "init manager", null);
        this.f260236b.f(this.f260244j);
        this.f260243i = true;
    }

    public final void c(boolean z16) {
        if (this.f260242h != z16) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "Auto play state changed from " + this.f260242h + " to " + z16, null);
        }
        this.f260242h = z16;
    }

    public final void d(View view, NearbyLivePreviewView nearbyLivePreviewView, ga2.b bVar, boolean z16) throws Resources.NotFoundException {
        boolean z17;
        FinderObject feedObject;
        jp1 liveInfo;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.t0p);
        if (frameLayout == null) {
            m2.s("FinderLiveMicAnchorAutoPlayManager", "checkAutoPlay failed data:" + bVar + " return for view:" + view + " due to livePlayerContainer == null", null);
            e(nearbyLivePreviewView, true);
            return;
        }
        p pVar = bVar.f236955f;
        FinderItem finderItem = pVar != null ? pVar.D : null;
        String string = (finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? null : liveInfo.getString(3);
        if (TextUtils.isEmpty(string)) {
            m2.s("FinderLiveMicAnchorAutoPlayManager", "startPlay failed: empty url for data:" + bVar, null);
            e(nearbyLivePreviewView, true);
            return;
        }
        if (z16) {
            this.f260239e = bVar;
        } else {
            this.f260241g = bVar;
        }
        ViewParent parent = nearbyLivePreviewView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            z17 = true;
        } else if (o.b(viewGroup, frameLayout)) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "previewView already in correct container:" + frameLayout + ", no need to add", null);
            z17 = false;
        } else {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "Moving previewView from different parent:" + viewGroup + " to livePlayerContainer", null);
            viewGroup.removeView(nearbyLivePreviewView);
            z17 = true;
        }
        if (z17) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "Adding previewView to livePlayerContainer:" + frameLayout, null);
            frameLayout.addView(nearbyLivePreviewView);
        } else {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "Skipping addView as previewView is already in correct container", null);
        }
        fg2.a f114615m = nearbyLivePreviewView.getF114615m();
        if (o.b(f114615m != null ? f114615m.f229046a : null, string)) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "startPlay: same url, skipping play for data:" + bVar, null);
            return;
        }
        if (finderItem != null) {
            if (string != null) {
                m2.j("FinderLiveMicAnchorAutoPlayManager", "startPlay: starting play for data:" + bVar, null);
                e(nearbyLivePreviewView, false);
                nearbyLivePreviewView.setMediaSource(new fg2.a(string, new f1(finderItem), bVar.f236956g));
                nearbyLivePreviewView.setMute(true);
                f.K(nearbyLivePreviewView, null, null, null, null, 15, null);
                return;
            }
        }
        m2.s("FinderLiveMicAnchorAutoPlayManager", "startPlay: finderItem  is null for data:" + bVar, null);
        e(nearbyLivePreviewView, false);
    }

    public final void e(NearbyLivePreviewView nearbyLivePreviewView, boolean z16) {
        m2.j("FinderLiveMicAnchorAutoPlayManager", "stopPlayWithPreviewView for view:" + nearbyLivePreviewView + ", removeFromParent:" + z16, null);
        nearbyLivePreviewView.stop();
        nearbyLivePreviewView.release();
        nearbyLivePreviewView.f114615m = null;
        if (z16) {
            ViewParent parent = nearbyLivePreviewView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(nearbyLivePreviewView);
            }
        }
    }
}
