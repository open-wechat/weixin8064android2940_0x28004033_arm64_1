package dg2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.m;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.l10;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import dz0.qa;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oe2.z3;
import ph5.n0;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes2.dex */
public final class e extends r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f211127e;

    /* renamed from: f, reason: collision with root package name */
    public final int f211128f;

    /* renamed from: g, reason: collision with root package name */
    public final float f211129g;

    /* renamed from: h, reason: collision with root package name */
    public final p f211130h;

    /* renamed from: i, reason: collision with root package name */
    public final float f211131i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f211132m;

    public e(boolean z16, int i16, float f16, p jumProfileCallback) {
        o.g(jumProfileCallback, "jumProfileCallback");
        this.f211127e = z16;
        this.f211128f = i16;
        this.f211129g = f16;
        this.f211130h = jumProfileCallback;
        this.f211131i = a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45349c64;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0116  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r23, c75.c r24, int r25, int r26, boolean r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dg2.e.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }

    public final void n(s0 s0Var, q04 q04Var, l10 l10Var) {
        String string;
        String string2;
        String string3;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media3;
        FinderMedia finderMedia3;
        ImageView imageView = (ImageView) s0Var.n(R.id.f43475o70);
        View viewN = s0Var.n(R.id.icp);
        if (imageView == null) {
            m2.s("Finder.Loader", "bindCover return for thumbIv is null.", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.j8k);
        float f16 = this.f211131i;
        int i16 = (this.f211128f - ((int) f16)) / 2;
        float f17 = this.f211129g;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i17 = (int) (i16 * 0.6666f * f17);
        layoutParams.height = i17;
        imageView.setLayoutParams(layoutParams);
        viewN.getLayoutParams().width = layoutParams.width;
        viewN.getLayoutParams().height = layoutParams.height;
        viewGroup.getLayoutParams().height = i17;
        ViewGroup viewGroup2 = this.f211132m;
        ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i16;
        }
        ViewGroup viewGroup3 = this.f211132m;
        ViewGroup.LayoutParams layoutParams3 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (((r10 - (((int) f16) * 2)) / 2) * f17);
        }
        ImageView imageView2 = (ImageView) s0Var.n(R.id.f42887lt1);
        imageView2.getLayoutParams().height = layoutParams.height / 3;
        ImageView imageView3 = (ImageView) s0Var.n(R.id.f42888lt2);
        imageView3.getLayoutParams().height = layoutParams.height / 3;
        ImageView imageView4 = (ImageView) s0Var.n(R.id.f42889lt3);
        imageView4.getLayoutParams().height = layoutParams.height / 3;
        FinderObject finderObject = (FinderObject) n0.Y(l10Var.f101388n, 0);
        if (finderObject == null || (objectDesc3 = finderObject.getObjectDesc()) == null || (media3 = objectDesc3.getMedia()) == null || (finderMedia3 = (FinderMedia) n0.X(media3)) == null) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(finderMedia3.getThumbUrl());
            String thumb_url_token = finderMedia3.getThumb_url_token();
            boolean z16 = x8.f182599a;
            if (thumb_url_token == null) {
                thumb_url_token = "";
            }
            sb6.append(thumb_url_token);
            string = sb6.toString();
        }
        List list = l10Var.f101388n;
        FinderObject finderObject2 = (FinderObject) n0.Y(list, 1);
        if (finderObject2 == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (media2 = objectDesc2.getMedia()) == null || (finderMedia2 = (FinderMedia) n0.X(media2)) == null) {
            string2 = null;
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(finderMedia2.getThumbUrl());
            String thumb_url_token2 = finderMedia2.getThumb_url_token();
            boolean z17 = x8.f182599a;
            if (thumb_url_token2 == null) {
                thumb_url_token2 = "";
            }
            sb7.append(thumb_url_token2);
            string2 = sb7.toString();
        }
        FinderObject finderObject3 = (FinderObject) n0.Y(list, 2);
        if (finderObject3 == null || (objectDesc = finderObject3.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null) {
            string3 = null;
        } else {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(finderMedia.getThumbUrl());
            String thumb_url_token3 = finderMedia.getThumb_url_token();
            boolean z18 = x8.f182599a;
            if (thumb_url_token3 == null) {
                thumb_url_token3 = "";
            }
            sb8.append(thumb_url_token3);
            string3 = sb8.toString();
        }
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        w wVar = new w(string, null, 2, null);
        o1 o1Var = o1.f319037s;
        dVarE.c(wVar, imageView2, p1Var.h(o1Var));
        p1Var.e().c(new w(string2, null, 2, null), imageView3, p1Var.h(o1Var));
        p1Var.e().c(new w(string3, null, 2, null), imageView4, p1Var.h(o1Var));
        String string4 = q04Var.getString(16);
        boolean z19 = x8.f182599a;
        if (string4 == null) {
            string4 = "";
        }
        String string5 = q04Var.getString(20);
        if (string5 == null) {
            string5 = "";
        }
        String strConcat = string4.concat(string5);
        if (x8.K0(strConcat)) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append(q04Var.getString(1));
            String string6 = q04Var.getString(19);
            sb9.append(string6 != null ? string6 : "");
            strConcat = sb9.toString();
        }
        String str = strConcat;
        jp1 liveInfo = l10Var.getFeedObject().getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            p1Var.e().c(new z3(str, f40.f119621e), imageView, this.f211127e ? p1Var.h(o1.f319041w) : p1Var.h(o1.f319025d));
            return;
        }
        m mVarC = bv4.n0.c(qa.class);
        o.f(mVarC, "getService(...)");
        qa.ye((qa) mVarC, imageView, str, 0, 4, null);
    }
}
