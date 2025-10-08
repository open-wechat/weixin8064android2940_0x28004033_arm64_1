package s72;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.to;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.an0;
import wq4.bz3;
import wq4.c36;
import wq4.jp3;
import wq4.o36;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class c5 extends u42.c implements u42.h, v42.f {

    /* renamed from: e */
    public ViewGroup f352852e;

    /* renamed from: f */
    public ViewGroup f352853f;

    /* renamed from: g */
    public ViewGroup f352854g;

    /* renamed from: h */
    public ViewGroup f352855h;

    /* renamed from: i */
    public MMNeat7extView f352856i;

    /* renamed from: m */
    public o36 f352857m;

    /* renamed from: n */
    public c36 f352858n;

    /* renamed from: o */
    public Integer f352859o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void C3() throws Exception {
        CharSequence descriptionSpan;
        CharSequence descriptionSpan2;
        FinderItem feedObject;
        FinderItem feedObject2;
        FinderItem feedObject3;
        FinderObject feedObject4;
        zd2 object_extend;
        bz3 bz3Var;
        an0 an0VarD;
        FinderItem feedObject5;
        FinderItem feedObject6;
        an0 styleInfo;
        LinkedList list;
        Object next;
        Object next2;
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        ViewGroup viewGroup = s0Var != null ? (ViewGroup) s0Var.n(R.id.sa4) : null;
        this.f352852e = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new y4(this));
        }
        c75.s0 s0Var2 = gVar.f369890i;
        this.f352853f = s0Var2 != null ? (ViewGroup) s0Var2.n(R.id.iho) : null;
        c75.s0 s0Var3 = gVar.f369890i;
        this.f352854g = s0Var3 != null ? (ViewGroup) s0Var3.n(R.id.su6) : null;
        c75.s0 s0Var4 = gVar.f369890i;
        this.f352855h = s0Var4 != null ? (ViewGroup) s0Var4.n(R.id.hyr) : null;
        c75.s0 s0Var5 = gVar.f369890i;
        this.f352856i = s0Var5 != null ? (MMNeat7extView) s0Var5.n(R.id.su4) : null;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (baseFinderFeed != null && (feedObject6 = baseFinderFeed.getFeedObject()) != null && (styleInfo = feedObject6.getStyleInfo()) != null && (list = styleInfo.getList(12)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((jp3) next).getInteger(0) == 13) {
                        break;
                    }
                }
            }
            jp3 jp3Var = (jp3) next;
            this.f352857m = jp3Var != null ? (o36) jp3Var.getCustom(5) : null;
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it5.next();
                    if (((jp3) next2).getInteger(0) == 15) {
                        break;
                    }
                }
            }
            jp3 jp3Var2 = (jp3) next2;
            this.f352858n = jp3Var2 != null ? (c36) jp3Var2.getCustom(7) : null;
        }
        BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
        FinderObject finderObject = (baseFinderFeed2 == null || (feedObject5 = baseFinderFeed2.getFeedObject()) == null) ? null : feedObject5.getFinderObject();
        boolean z16 = ((finderObject == null || (an0VarD = FinderItem.Companion.d(finderObject)) == null) ? 0 : an0VarD.getInteger(0)) > 0;
        c36 c36Var = this.f352858n;
        boolean z17 = c36Var != null && c36Var.getBoolean(0);
        boolean z18 = this.f352857m != null;
        BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
        boolean z19 = (baseFinderFeed3 == null || (feedObject3 = baseFinderFeed3.getFeedObject()) == null || (feedObject4 = feedObject3.getFeedObject()) == null || (object_extend = feedObject4.getObject_extend()) == null || (bz3Var = (bz3) object_extend.getCustom(44)) == null || !bz3Var.getBoolean(0)) ? false : true;
        if (z16 || !(z17 || z18 || z19)) {
            MMNeat7extView mMNeat7extView = this.f352856i;
            if (mMNeat7extView != null) {
                mMNeat7extView.setVisibility(8);
            }
        } else {
            MMNeat7extView mMNeat7extView2 = this.f352856i;
            BaseFinderFeed baseFinderFeed4 = gVar.f369889h;
            CharSequence charSequenceSubSequence = "";
            if (baseFinderFeed4 == null || (feedObject2 = baseFinderFeed4.getFeedObject()) == null || (descriptionSpan = feedObject2.getDescriptionSpan()) == null) {
                descriptionSpan = "";
            }
            com.tencent.mm.plugin.finder.feed.ui.r2 r2Var = com.tencent.mm.plugin.finder.feed.ui.r2.f104677a;
            to toVarB = r2Var.b(mMNeat7extView2 != null ? mMNeat7extView2.getContext() : null, gVar.f369889h);
            if ((descriptionSpan.length() == 0) && toVarB == null) {
                if (mMNeat7extView2 != null) {
                    mMNeat7extView2.setVisibility(8);
                }
            } else if (mMNeat7extView2 != null) {
                BaseFinderFeed baseFinderFeed5 = gVar.f369889h;
                if (baseFinderFeed5 == null || (feedObject = baseFinderFeed5.getFeedObject()) == null || (descriptionSpan2 = feedObject.getDescriptionSpan()) == null) {
                    descriptionSpan2 = "";
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(descriptionSpan2);
                if (toVarB != null) {
                    spannableStringBuilder.insert(0, (CharSequence) " ");
                    spannableStringBuilder.setSpan(toVarB, 0, 1, 17);
                }
                c75.s0 s0Var6 = gVar.f369890i;
                to toVarA = r2Var.a(s0Var6 != null ? s0Var6.f20431e : null, gVar.f369889h);
                if (toVarA != null) {
                    int iE = wk5.n0.E(spannableStringBuilder);
                    while (true) {
                        if (-1 >= iE) {
                            break;
                        }
                        if (!(spannableStringBuilder.charAt(iE) == '\n')) {
                            charSequenceSubSequence = spannableStringBuilder.subSequence(0, iE + 1);
                            break;
                        }
                        iE--;
                    }
                    spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(toVarA, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                mMNeat7extView2.b(new SpannableString(spannableStringBuilder));
                mMNeat7extView2.setVisibility(0);
            }
        }
        ViewGroup viewGroup2 = this.f352853f;
        if (viewGroup2 != null) {
            s65.a1.h(viewGroup2, new z4(this));
        }
        ViewGroup viewGroup3 = this.f352853f;
        if (viewGroup3 != null) {
            viewGroup3.setOnClickListener(new a5(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0149  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.c5.D3():void");
    }

    @Override // u42.c
    public void I3() {
        ViewGroup viewGroup = this.f352852e;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
