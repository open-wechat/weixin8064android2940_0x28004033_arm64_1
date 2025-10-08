package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.um;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "m", "Ldi5/a;", "getShowEditPanel", "()Ldi5/a;", "setShowEditPanel", "(Ldi5/a;)V", "showEditPanel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveNewFansClubAnnouncementView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f109687d;

    /* renamed from: e, reason: collision with root package name */
    public View f109688e;

    /* renamed from: f, reason: collision with root package name */
    public View f109689f;

    /* renamed from: g, reason: collision with root package name */
    public MMSwitchBtn f109690g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f109691h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f109692i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.a showEditPanel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveNewFansClubAnnouncementView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }

    public final void a(Context context) {
        this.f109687d = context;
        View viewInflate = View.inflate(context, R.layout.diz, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109688e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.fdi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109689f = viewFindViewById;
        View view = this.f109688e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.qp8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109690g = (MMSwitchBtn) viewFindViewById2;
        View view2 = this.f109688e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.fdh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109691h = (TextView) viewFindViewById3;
        View view3 = this.f109688e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.fsi);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109692i = (ImageView) viewFindViewById4;
        MMSwitchBtn mMSwitchBtn = this.f109690g;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("showAnnouncementSwitch");
            throw null;
        }
        mMSwitchBtn.setSwitchListener(new y8(this, context));
        View view4 = this.f109689f;
        if (view4 != null) {
            view4.setOnClickListener(new z8(this));
        } else {
            kotlin.jvm.internal.o.o("announcementContentContainer");
            throw null;
        }
    }

    public final void b(um umVar) {
        boolean z16 = true;
        if ((umVar != null ? umVar.getString(1) : null) == null) {
            MMSwitchBtn mMSwitchBtn = this.f109690g;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("showAnnouncementSwitch");
                throw null;
            }
            mMSwitchBtn.setCheck(false);
            View view = this.f109689f;
            if (view == null) {
                kotlin.jvm.internal.o.o("announcementContentContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView", "updateContent", "(Lcom/tencent/mm/protocal/protobuf/Bulletin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView", "updateContent", "(Lcom/tencent/mm/protocal/protobuf/Bulletin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        MMSwitchBtn mMSwitchBtn2 = this.f109690g;
        if (mMSwitchBtn2 == null) {
            kotlin.jvm.internal.o.o("showAnnouncementSwitch");
            throw null;
        }
        mMSwitchBtn2.setCheck(true);
        View view2 = this.f109689f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("announcementContentContainer");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView", "updateContent", "(Lcom/tencent/mm/protocal/protobuf/Bulletin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView", "updateContent", "(Lcom/tencent/mm/protocal/protobuf/Bulletin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f109691h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("announcementContent");
            throw null;
        }
        String string = umVar.getString(1);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        String string2 = umVar.getString(2);
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            ImageView imageView = this.f109692i;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("announcementContentPic");
                throw null;
            }
        }
        ImageView imageView2 = this.f109692i;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("announcementContentPic");
            throw null;
        }
        imageView2.setVisibility(0);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(umVar.getString(2), f40.f119622f), p1Var.h(oe2.o1.f319037s));
        ImageView imageView3 = this.f109692i;
        if (imageView3 != null) {
            cVarB.c(imageView3);
        } else {
            kotlin.jvm.internal.o.o("announcementContentPic");
            throw null;
        }
    }

    public final di5.a getShowEditPanel() {
        return this.showEditPanel;
    }

    public final void setShowEditPanel(di5.a aVar) {
        this.showEditPanel = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveNewFansClubAnnouncementView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        a(context);
    }
}
