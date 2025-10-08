package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import fn0.b;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import ki3.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import qq4.q;
import th3.m;
import ui3.e1;
import ui3.f1;
import ui3.g1;
import ui3.h1;
import ui3.i1;
import ui3.j1;
import ui3.k1;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "Landroid/view/View;", "w", "Loh5/g;", "getCloseView", "()Landroid/view/View;", "closeView", "x", "getFuncBottomParent", "funcBottomParent", "Landroid/widget/Button;", "y", "getFinishBtn", "()Landroid/widget/Button;", "finishBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RecordEditPhotoPluginLayout extends EditPhotoPluginLayout {
    public int A;
    public final float B;
    public boolean C;
    public final GestureDetector D;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final g closeView;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final g funcBottomParent;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public final g finishBtn;

    /* renamed from: z, reason: collision with root package name */
    public int f146614z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordEditPhotoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.closeView = h.a(new e1(this));
        this.funcBottomParent = h.a(new g1(this));
        this.finishBtn = h.a(new f1(this));
        this.f146614z = -1;
        this.A = -1;
        this.B = 0.8f;
        GestureDetector gestureDetector = new GestureDetector(getContext(), new k1(this));
        this.D = gestureDetector;
        View funcBottomParent = getFuncBottomParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        Float fValueOf = Float.valueOf(0.0f);
        arrayList.add(fValueOf);
        Collections.reverse(arrayList);
        a.d(funcBottomParent, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        funcBottomParent.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(funcBottomParent, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View closeView = getCloseView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(fValueOf);
        Collections.reverse(arrayList2);
        a.d(closeView, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        closeView.setAlpha(((Float) arrayList2.get(0)).floatValue());
        a.f(closeView, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        gestureDetector.setIsLongpressEnabled(false);
    }

    public static final void A(RecordEditPhotoPluginLayout recordEditPhotoPluginLayout) {
        if (recordEditPhotoPluginLayout.getFuncBottomParent().getVisibility() == 0 && recordEditPhotoPluginLayout.getCloseView().getVisibility() == 0) {
            View funcBottomParent = recordEditPhotoPluginLayout.getFuncBottomParent();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(funcBottomParent, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            funcBottomParent.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(funcBottomParent, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View closeView = recordEditPhotoPluginLayout.getCloseView();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            a.d(closeView, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            closeView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(closeView, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recordEditPhotoPluginLayout.C = true;
            return;
        }
        if (recordEditPhotoPluginLayout.C) {
            View funcBottomParent2 = recordEditPhotoPluginLayout.getFuncBottomParent();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(funcBottomParent2, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            funcBottomParent2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(funcBottomParent2, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View closeView2 = recordEditPhotoPluginLayout.getCloseView();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(closeView2, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            closeView2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(closeView2, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout", "onClickToChangeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            recordEditPhotoPluginLayout.C = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getCloseView() {
        Object value = ((n) this.closeView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final Button getFinishBtn() {
        Object value = ((n) this.finishBtn).getValue();
        o.f(value, "getValue(...)");
        return (Button) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getFuncBottomParent() {
        Object value = ((n) this.funcBottomParent).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) throws Resources.NotFoundException, IOException {
        RecordConfigProvider configProvider = getConfigProvider();
        Bundle bundle = configProvider != null ? configProvider.M : null;
        if (bundle != null) {
            int i16 = bundle.getInt("key_preview_location_type", -1);
            int i17 = bundle.getInt("key_preview_margin_top", -1);
            int i18 = bundle.getInt("key_back_margin_top", -1);
            int i19 = bundle.getInt("key_edit_control_margin_bottom", -1);
            m2.j("MicroMsg.ImproveEditPhotoPluginLayout", "changeUILocation >> previewLocationType: " + i16 + ", previewMarginTop: " + i17 + ", closeMarginTop: " + i18 + ", editControlMarginBottom: " + i19, null);
            if (i16 != -1 && i17 != -1 && i18 != -1 && i19 != -1) {
                ViewGroup.LayoutParams layoutParams = getCloseView().getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int iA = i18 - lk.a(getContext(), 6);
                if (iA > 0) {
                    layoutParams2.topMargin = iA;
                    getCloseView().setLayoutParams(layoutParams2);
                }
                ViewGroup.LayoutParams layoutParams3 = getFuncBottomParent().getLayoutParams();
                o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                int iC = nk.c(getFuncBottomParent().getContext());
                int iA2 = (i19 - lk.a(getContext(), 40)) - iC;
                int iA3 = iA2 - lk.a(getContext(), 6);
                m2.j("MicroMsg.ImproveEditPhotoPluginLayout", "changeEditControlLocation >> " + i19 + ", " + iA2 + ", " + iA3 + ", " + iC, null);
                if (iA3 > 0) {
                    layoutParams4.bottomMargin = iA3;
                    getFuncBottomParent().setLayoutParams(layoutParams4);
                }
                if (i16 != 2) {
                    this.f146614z = i16;
                    this.A = i17;
                } else {
                    this.f146614z = i16;
                    this.A = -1;
                }
            }
        }
        ViewGroup.LayoutParams layoutParams5 = getFinishBtn().getLayoutParams();
        o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        float dimension = getResources().getDimension(R.dimen.f37402a91);
        float dimension2 = getResources().getDimension(R.dimen.f36466bo);
        float dimension3 = getResources().getDimension(R.dimen.f36490c9);
        m mVar = m.f364581a;
        Context context = getFinishBtn().getContext();
        o.f(context, "getContext(...)");
        int iA4 = (int) mVar.a(context, dimension3);
        float dimension4 = getResources().getDimension(R.dimen.f37145up);
        float dimension5 = getResources().getDimension(R.dimen.f37146uq);
        getFinishBtn().setPadding(iA4, 0, iA4, 0);
        getFinishBtn().setTextSize(0, is4.a.f(getFinishBtn().getContext(), R.dimen.f36708ia));
        Context context2 = getFinishBtn().getContext();
        o.f(context2, "getContext(...)");
        layoutParams6.width = (int) mVar.a(context2, dimension2);
        Context context3 = getFinishBtn().getContext();
        o.f(context3, "getContext(...)");
        layoutParams6.height = (int) mVar.a(context3, dimension);
        Context context4 = getFinishBtn().getContext();
        o.f(context4, "getContext(...)");
        layoutParams6.leftMargin = (int) mVar.a(context4, dimension4);
        Context context5 = getFinishBtn().getContext();
        o.f(context5, "getContext(...)");
        layoutParams6.rightMargin = (int) mVar.a(context5, dimension5);
        getFinishBtn().setLayoutParams(layoutParams6);
        int dimension6 = (int) getResources().getDimension(R.dimen.a2g);
        int dimension7 = (int) getResources().getDimension(R.dimen.f37147ur);
        int dimension8 = (int) getResources().getDimension(R.dimen.f37402a91);
        View viewFindViewById = findViewById(R.id.d7o);
        o.f(viewFindViewById, "findViewById(...)");
        mVar.c(viewFindViewById, dimension6, dimension7, dimension8);
        View viewFindViewById2 = findViewById(R.id.d7f);
        o.f(viewFindViewById2, "findViewById(...)");
        mVar.c(viewFindViewById2, dimension6, dimension7, dimension8);
        View viewFindViewById3 = findViewById(R.id.d7p);
        o.f(viewFindViewById3, "findViewById(...)");
        mVar.c(viewFindViewById3, dimension6, dimension7, dimension8);
        View viewFindViewById4 = findViewById(R.id.d8r);
        o.f(viewFindViewById4, "findViewById(...)");
        mVar.c(viewFindViewById4, dimension6, dimension7, dimension8);
        getFuncBottomParent().post(new h1(this));
        getCloseView().post(new i1(this));
        this.C = false;
        if (this.f146614z != -1) {
            getEditPhotoWrapper().f290190u = this.A;
        }
        getEditPhotoWrapper().f290191v = this.B;
        super.q(bVar);
        p0 editPhotoWrapper = getEditPhotoWrapper();
        j1 j1Var = new j1(this);
        editPhotoWrapper.getClass();
        q qVar = editPhotoWrapper.f290184o;
        if (qVar != null) {
            ((qq4.n) qVar).f339143o = j1Var;
        }
    }
}
