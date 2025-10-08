package com.tencent.mm.plugin.finder.feed.ui.fragment;

import ah0.v;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import b32.s1;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.forward.m;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.u;
import gj0.b;
import i52.e;
import i52.f;
import i52.g;
import i52.h;
import i52.i;
import i52.j;
import i52.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.n;
import ph5.n0;
import pp2.f5;
import qo4.w1;
import tq4.lf;
import vc4.c;
import x90.x;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCommentShareDialogFragment extends DialogFragment {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f104287n = 0;

    /* renamed from: d, reason: collision with root package name */
    public final BaseFinderFeed f104288d;

    /* renamed from: e, reason: collision with root package name */
    public final long f104289e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderCommentInfo f104290f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderCommentInfo f104291g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f104292h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f104293i;

    /* renamed from: m, reason: collision with root package name */
    public w1 f104294m;

    public FinderCommentShareDialogFragment(BaseFinderFeed feed, long j16, FinderCommentInfo finderCommentInfo, FinderCommentInfo finderCommentInfo2, byte[] qrBytes) {
        o.g(feed, "feed");
        o.g(qrBytes, "qrBytes");
        this.f104288d = feed;
        this.f104289e = j16;
        this.f104290f = finderCommentInfo;
        this.f104291g = finderCommentInfo2;
        this.f104292h = qrBytes;
    }

    public static final void O(FinderCommentShareDialogFragment finderCommentShareDialogFragment, View view, int i16, int i17) {
        int iB = (j8.f96799a.b(finderCommentShareDialogFragment.getContext()) - i16) - nk.h(finderCommentShareDialogFragment.getContext());
        Resources resources = view.getContext().getResources();
        int dimensionPixelOffset = iB - (resources != null ? resources.getDimensionPixelOffset(R.dimen.f36470br) : 0);
        float dimensionPixelOffset2 = 1.0f;
        if (i16 != 0) {
            float f16 = i17 != 0 ? dimensionPixelOffset / i17 : 1.0f;
            if (f16 <= 1.0f) {
                dimensionPixelOffset2 = f16;
            }
        } else {
            dimensionPixelOffset2 = 1.0f - ((view.getContext().getResources() != null ? r6.getDimensionPixelOffset(R.dimen.f36481c1) : 0) / r0.c());
        }
        view.setScaleX(dimensionPixelOffset2);
        view.setScaleY(dimensionPixelOffset2);
        view.setTranslationY(((-view.getMeasuredHeight()) * (1 - dimensionPixelOffset2)) / 2);
    }

    public final String P(FinderMedia finderMedia) {
        String coverUrl;
        String cover_url_token;
        String strConcat;
        String share_cover_url;
        String share_cover_url_token;
        String thumbUrl;
        String thumb_url_token;
        String coverUrl2 = finderMedia != null ? finderMedia.getCoverUrl() : null;
        String str = "";
        if (coverUrl2 == null || coverUrl2.length() == 0) {
            if (finderMedia == null || (thumbUrl = finderMedia.getThumbUrl()) == null) {
                thumbUrl = "";
            }
            if (finderMedia == null || (thumb_url_token = finderMedia.getThumb_url_token()) == null) {
                thumb_url_token = "";
            }
            strConcat = thumbUrl.concat(thumb_url_token);
        } else {
            if (finderMedia == null || (coverUrl = finderMedia.getCoverUrl()) == null) {
                coverUrl = "";
            }
            if (finderMedia == null || (cover_url_token = finderMedia.getCover_url_token()) == null) {
                cover_url_token = "";
            }
            strConcat = coverUrl.concat(cover_url_token);
        }
        String share_cover_url2 = finderMedia != null ? finderMedia.getShare_cover_url() : null;
        if (share_cover_url2 == null || share_cover_url2.length() == 0) {
            return strConcat;
        }
        if (finderMedia == null || (share_cover_url = finderMedia.getShare_cover_url()) == null) {
            share_cover_url = "";
        }
        if (finderMedia != null && (share_cover_url_token = finderMedia.getShare_cover_url_token()) != null) {
            str = share_cover_url_token;
        }
        return share_cover_url.concat(str);
    }

    public final SourceImgInfo S() {
        LinkedList<FinderMedia> media;
        Uri.Builder builderBuildUpon = Uri.parse("https://weixin.qq.com/findercomment").buildUpon();
        o.f(builderBuildUpon, "buildUpon(...)");
        BaseFinderFeed baseFinderFeed = this.f104288d;
        FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        String strP = P((objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : (FinderMedia) n0.X(media));
        String str = String.format("0x%08X", Arrays.copyOf(new Object[]{Integer.valueOf(lf.f366626g)}, 1));
        o.f(str, "format(...)");
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(ProviderConstants.API_COLNAME_FEATURE_VERSION, str).appendQueryParameter("feedid", v.t(baseFinderFeed.getFeedObject().getId())).appendQueryParameter("nonceid", baseFinderFeed.getFeedObject().getObjectNonceId()).appendQueryParameter("commentid", v.t(this.f104289e)).appendQueryParameter("forbidShowSource", "0");
        FinderObjectDesc objectDesc2 = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter(FFmpegMetadataRetriever.METADATA_KEY_TITLE, objectDesc2 != null ? objectDesc2.getDescription() : null).appendQueryParameter("cover", strP);
        s1 contact = baseFinderFeed.getContact();
        builderAppendQueryParameter2.appendQueryParameter("nickname", contact != null ? contact.G0() : null);
        String string = builderBuildUpon.toString();
        o.f(string, "toString(...)");
        return new SourceImgInfo(string, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x069b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(com.tencent.mm.protocal.protobuf.FinderCommentInfo r41, android.view.ViewGroup r42) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment.T(com.tencent.mm.protocal.protobuf.FinderCommentInfo, android.view.ViewGroup):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.f49821jb;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.e2o, (ViewGroup) null);
        ViewGroup viewGroup2 = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        this.f104293i = viewGroup2;
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Exception {
        LinkedList<FinderMedia> media;
        Window window;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.f104293i;
        if (viewGroup == null) {
            return;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.sn6);
        Dialog dialog = getDialog();
        boolean z16 = true;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        FinderMedia finderMedia = null;
        WindowManager.LayoutParams attributes = (dialog2 == null || (window = dialog2.getWindow()) == null) ? null : window.getAttributes();
        if (attributes != null) {
            attributes.windowAnimations = R.style.f49628e6;
        }
        ((m) ((w1) bv4.n0.c(w1.class))).getClass();
        this.f104294m = new m();
        Context context = getContext();
        if (context == null) {
            return;
        }
        i1 i1Var = new i1(context, 0, true);
        Window windowD = i1Var.d();
        if (windowD != null) {
            windowD.setDimAmount(0.0f);
        }
        i1Var.f198461i = new e(i1Var, context);
        i1Var.f198463m = new f(context);
        i1Var.f198469q = new g(this, viewFindViewById);
        i1Var.f198475t = new h(this, viewFindViewById);
        i1Var.f198453d = new i(this);
        i1Var.f198464n = new j(this, context, i1Var);
        i1Var.f198477u = new l(this, viewFindViewById);
        view.post(new i52.m(i1Var));
        View viewFindViewById2 = viewGroup.findViewById(R.id.f40494sn4);
        o.f(viewFindViewById2, "findViewById(...)");
        T(this.f104290f, (ViewGroup) viewFindViewById2);
        View viewFindViewById3 = viewGroup.findViewById(R.id.f40495sn5);
        o.f(viewFindViewById3, "findViewById(...)");
        T(this.f104291g, (ViewGroup) viewFindViewById3);
        View viewFindViewById4 = viewGroup.findViewById(R.id.f40492sn2);
        o.f(viewFindViewById4, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4;
        ImageView imageView = (ImageView) viewGroup2.findViewById(R.id.f40490sn0);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewGroup2.findViewById(R.id.f40491sn1);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.sn7);
        ImageView imageView2 = (ImageView) viewGroup2.findViewById(R.id.ehq);
        c cVar = c.f380935a;
        o.d(imageView2);
        cVar.f(imageView2);
        x xVar = (x) bv4.n0.c(x.class);
        Context context2 = getContext();
        BaseFinderFeed baseFinderFeed = this.f104288d;
        String nickName = baseFinderFeed.getFeedObject().getNickName();
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(context2, nickName));
        viewGroup2.getContext();
        float f16 = 400;
        textView.setTextSize(1, (js4.e.g() * 15.0f) / f16);
        x xVar2 = (x) bv4.n0.c(x.class);
        Context context3 = getContext();
        SpannableString descriptionSpan = baseFinderFeed.getFeedObject().getDescriptionSpan();
        ((w90.e) xVar2).getClass();
        mMNeat7extView.b(a0.i(context3, descriptionSpan));
        viewGroup2.getContext();
        mMNeat7extView.l(1, (15.0f * js4.e.g()) / f16);
        CharSequence charSequenceA = mMNeat7extView.a();
        if (charSequenceA != null && charSequenceA.length() != 0) {
            z16 = false;
        }
        if (z16) {
            mMNeat7extView.setVisibility(8);
        } else {
            mMNeat7extView.setVisibility(0);
        }
        FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
        if (objectDesc != null && (media = objectDesc.getMedia()) != null) {
            finderMedia = (FinderMedia) n0.X(media);
        }
        gj0.c cVarA = new m1((ij0.e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(P(finderMedia), f40.f119622f));
        o.d(imageView);
        ((b) cVarA).b(imageView, false);
        ((ImageView) viewGroup2.findViewById(R.id.sn8)).setImageBitmap(com.tencent.mm.sdk.platformtools.x.C(this.f104292h));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i1Var.f198455e = new i52.o(viewFindViewById, this, i1Var);
    }
}
