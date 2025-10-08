package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.layout.AvatarLayoutManager;
import com.tencent.mm.ui.gk;
import di5.a;
import di5.p;
import g24.e;
import g24.h;
import j24.r;
import j24.s;
import j24.t;
import j24.u;
import j24.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import q14.k;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\u0006\u00102\u001a\u000201\u00a2\u0006\u0004\b3\u00104B\u001b\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b3\u00105J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R.\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R6\u0010(\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010\u0011\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015\u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView;", "Landroid/widget/RelativeLayout;", "", "", "userList", "Loh5/f0;", "setUserList", "value", "d", "Ljava/lang/String;", "getChatRoom", "()Ljava/lang/String;", "setChatRoom", "(Ljava/lang/String;)V", "chatRoom", "Lkotlin/Function0;", "u", "Ldi5/a;", "getOnClose", "()Ldi5/a;", "setOnClose", "(Ldi5/a;)V", "onClose", BaseSwitches.V, "getOnMenu", "setOnMenu", "onMenu", "w", "getOnAllFav", "setOnAllFav", "onAllFav", "Lkotlin/Function2;", "Landroid/widget/CompoundButton;", "", "x", "Ldi5/p;", "getOnCheckedFav", "()Ldi5/p;", "setOnCheckedFav", "(Ldi5/p;)V", "onCheckedFav", "y", "getOnClickRangeIcon", "setOnClickRangeIcon", "onClickRangeIcon", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class GalleryVerticalControlView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String chatRoom;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f162160e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f162161f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f162162g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f162163h;

    /* renamed from: i, reason: collision with root package name */
    public final FrameLayout f162164i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f162165m;

    /* renamed from: n, reason: collision with root package name */
    public final View f162166n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f162167o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f162168p;

    /* renamed from: q, reason: collision with root package name */
    public final CheckBox f162169q;

    /* renamed from: r, reason: collision with root package name */
    public k f162170r;

    /* renamed from: s, reason: collision with root package name */
    public h f162171s;

    /* renamed from: t, reason: collision with root package name */
    public AvatarLayoutManager f162172t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public a onClose;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public a onMenu;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public a onAllFav;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public p onCheckedFav;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public a onClickRangeIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryVerticalControlView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.f45543cx4, this);
        View viewFindViewById = findViewById(R.id.nnq);
        o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f162160e = imageView;
        View viewFindViewById2 = findViewById(R.id.no9);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f162161f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.nno);
        o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.f162163h = recyclerView;
        View viewFindViewById4 = findViewById(R.id.nnp);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f162164i = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.no5);
        o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById5;
        this.f162165m = imageView2;
        View viewFindViewById6 = findViewById(R.id.nod);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f162162g = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.nnn);
        o.f(viewFindViewById7, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById7;
        this.f162167o = imageView3;
        View viewFindViewById8 = findViewById(R.id.f43355no3);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f162166n = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.noc);
        o.f(viewFindViewById9, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById9;
        this.f162169q = checkBox;
        View viewFindViewById10 = findViewById(R.id.no_);
        o.f(viewFindViewById10, "findViewById(...)");
        ImageView imageView4 = (ImageView) viewFindViewById10;
        this.f162168p = imageView4;
        recyclerView.setItemAnimator(null);
        imageView2.setImageDrawable(gk.e(context, R.raw.icons_filled_more, -1));
        imageView3.setImageDrawable(gk.e(context, R.raw.icons_filled_contents, -1));
        imageView.setOnClickListener(new r(this));
        imageView2.setOnClickListener(new s(this));
        imageView3.setOnClickListener(new t(this));
        p pVar = this.onCheckedFav;
        checkBox.setOnCheckedChangeListener(pVar != null ? new v(pVar) : null);
        imageView4.setOnClickListener(new u(this));
    }

    public final void a(boolean z16) {
        ImageView imageView = this.f162161f;
        if (!z16) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_lock, getResources().getColor(R.color.a7v)));
        }
    }

    public final String getChatRoom() {
        return this.chatRoom;
    }

    public final a getOnAllFav() {
        return this.onAllFav;
    }

    public final p getOnCheckedFav() {
        return this.onCheckedFav;
    }

    public final a getOnClickRangeIcon() {
        return this.onClickRangeIcon;
    }

    public final a getOnClose() {
        return this.onClose;
    }

    public final a getOnMenu() {
        return this.onMenu;
    }

    public final void setChatRoom(String str) {
        this.chatRoom = str;
        h hVar = this.f162171s;
        e eVar = hVar instanceof e ? (e) hVar : null;
        if (eVar == null) {
            return;
        }
        eVar.f235250e = str;
    }

    public final void setOnAllFav(a aVar) {
        this.onAllFav = aVar;
    }

    public final void setOnCheckedFav(p pVar) {
        this.onCheckedFav = pVar;
    }

    public final void setOnClickRangeIcon(a aVar) {
        this.onClickRangeIcon = aVar;
    }

    public final void setOnClose(a aVar) {
        this.onClose = aVar;
    }

    public final void setOnMenu(a aVar) {
        this.onMenu = aVar;
    }

    public final void setUserList(List<String> userList) {
        o.g(userList, "userList");
        h hVar = this.f162171s;
        if (hVar != null) {
            ArrayList arrayList = hVar.f235259d;
            arrayList.clear();
            arrayList.add("");
            arrayList.addAll(userList);
            arrayList.add("");
        }
        h hVar2 = this.f162171s;
        if (hVar2 != null) {
            hVar2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GalleryVerticalControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
