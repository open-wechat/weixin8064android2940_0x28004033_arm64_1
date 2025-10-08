package r15;

import android.util.Pair;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;
import com.tencent.mm.ui.chatting.viewitems.g0;
import com.tencent.mm.ui.chatting.viewitems.rc;
import com.tencent.thumbplayer.api.TPOptionalID;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import org.json.JSONException;
import ph5.c0;
import q15.h;
import x61.r0;

/* loaded from: classes8.dex */
public final class f extends b0 {

    /* renamed from: g, reason: collision with root package name */
    public Animation f341504g;

    /* renamed from: h, reason: collision with root package name */
    public Animation f341505h;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f341502e = {15.0f, 12.0f, 9.0f, 6.0f, 3.0f};

    /* renamed from: f, reason: collision with root package name */
    public final long[] f341503f = {0, 50, 100, 150, 200};

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f341506i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f341507j = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    public final LinkedList f341508k = new LinkedList();

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f341509l = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f341510m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f341511n = new LinkedList();

    @Override // l23.c0
    public String f() {
        return "shakeVisibleBubblesAndAvatars";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        a0 a0VarK;
        AnimationSet animationSet;
        o.g(data, "data");
        l lVarR = r();
        l23.e eVar = this.f295323a;
        o.d(eVar);
        h hVar = (h) eVar;
        String str = "MicroMsg.MEShakeBubblesAndAvatar";
        m2.j("MicroMsg.MEShakeBubblesAndAvatar", "[MB] shake", null);
        Animation animation = this.f341504g;
        LinkedList linkedList = this.f341509l;
        LinkedList linkedList2 = this.f341506i;
        LinkedList linkedList3 = this.f341511n;
        LinkedList linkedList4 = this.f341508k;
        LinkedList linkedList5 = this.f341510m;
        LinkedList linkedList6 = this.f341507j;
        float[] fArr = this.f341502e;
        if (animation == null || this.f341505h == null) {
            this.f341504g = AnimationUtils.loadAnimation(a3.f181960a, R.anim.f34667ce);
            this.f341505h = AnimationUtils.loadAnimation(a3.f181960a, R.anim.f34668cf);
            int i16 = 0;
            while (i16 < 5) {
                float f16 = fArr[i16];
                long j16 = this.f341503f[i16];
                l lVar = lVarR;
                float f17 = (-2) * f16;
                h hVar2 = hVar;
                int i17 = i16;
                float f18 = 2 * f16;
                LinkedList linkedList7 = linkedList;
                LinkedList linkedList8 = linkedList2;
                List listI = c0.i(new e(f16, 50L, j16), new e(f17, 100L, 50 + j16), new e(f18, 100L, 150 + j16), new e(f17, 100L, 250 + j16), new e(f16, 50L, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE + j16));
                AnimationSet animationSetT = t(listI, 0.0f);
                animationSetT.addAnimation(this.f341504g);
                linkedList6.add(animationSetT);
                AnimationSet animationSetT2 = t(listI, 0.0f);
                animationSetT2.addAnimation(this.f341505h);
                linkedList5.add(animationSetT2);
                AnimationSet animationSetT3 = t(listI, 1.0f);
                animationSetT3.addAnimation(this.f341504g);
                linkedList4.add(animationSetT3);
                AnimationSet animationSetT4 = t(listI, 1.0f);
                animationSetT4.addAnimation(this.f341505h);
                linkedList3.add(animationSetT4);
                List listI2 = c0.i(new e(f16, 34L, j16), new e(f17, 67L, 34 + j16), new e(f18, 67L, 101 + j16), new e(f17, 67L, r0.CTRL_INDEX + j16), new e(f18, 67L, 235 + j16), new e(f17, 67L, 312 + j16), new e(f16, 34L, 379 + j16));
                AnimationSet animationSetT5 = t(listI2, 0.5f);
                animationSetT5.addAnimation(this.f341504g);
                linkedList8.add(animationSetT5);
                AnimationSet animationSetT6 = t(listI2, 0.5f);
                animationSetT6.addAnimation(this.f341505h);
                linkedList7.add(animationSetT6);
                linkedList = linkedList7;
                linkedList2 = linkedList8;
                str = str;
                lVarR = lVar;
                fArr = fArr;
                hVar = hVar2;
                i16 = i17 + 1;
            }
        }
        l lVar2 = lVarR;
        LinkedList linkedList9 = linkedList;
        LinkedList linkedList10 = linkedList2;
        float[] fArr2 = fArr;
        String str2 = str;
        List listC = s15.a.c(hVar.f332324i, true);
        if (listC == null) {
            m2.e(str2, "[MB] no visible views", null);
            a0VarK = h(1, "no visible views");
        } else {
            boolean zOptBoolean = data.optBoolean("isFrom", false);
            ArrayList arrayList = (ArrayList) listC;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                g0 g0Var = (g0) pair.second;
                View mainContainerView = g0Var instanceof rc ? ((rc) g0Var).f192280n : g0Var.getMainContainerView();
                ChattingAvatarImageView chattingAvatarImageView = g0Var.avatarIV;
                int size = (arrayList.size() - arrayList.indexOf(pair)) - 1;
                float[] fArr3 = fArr2;
                if (size >= fArr3.length) {
                    size = fArr3.length - 1;
                }
                if (mainContainerView != null) {
                    if (g0Var.chattingItem.I()) {
                        animationSet = (AnimationSet) (zOptBoolean ? linkedList4.get(size) : linkedList3.get(size));
                        o.d(animationSet);
                    } else {
                        animationSet = (AnimationSet) (zOptBoolean ? linkedList6.get(size) : linkedList5.get(size));
                        o.d(animationSet);
                    }
                    animationSet.setAnimationListener(new d(mainContainerView));
                    mainContainerView.startAnimation(animationSet);
                }
                if (chattingAvatarImageView != null) {
                    Object obj = zOptBoolean ? linkedList10.get(size) : linkedList9.get(size);
                    o.f(obj, "get(...)");
                    Animation animation2 = (Animation) obj;
                    animation2.setAnimationListener(new d(chattingAvatarImageView));
                    chattingAvatarImageView.startAnimation(animation2);
                }
                fArr2 = fArr3;
            }
            a0VarK = k();
        }
        lVar2.invoke(a0VarK);
    }

    public final AnimationSet t(List list, float f16) {
        AnimationSet animationSet = new AnimationSet(false);
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            e eVar = (e) list.get(i16);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, eVar.f341499a, 1, f16, 1, 0.0f);
            rotateAnimation.setDuration(eVar.f341500b);
            rotateAnimation.setStartOffset(eVar.f341501c);
            if (i16 == 0) {
                rotateAnimation.setInterpolator(new AccelerateInterpolator());
            } else if (i16 == list.size() - 1) {
                rotateAnimation.setInterpolator(new DecelerateInterpolator());
            } else {
                rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            }
            animationSet.addAnimation(rotateAnimation);
        }
        return animationSet;
    }
}
