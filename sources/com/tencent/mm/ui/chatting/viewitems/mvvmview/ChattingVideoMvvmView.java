package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import aw0.b3;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import hl.t;
import is4.a;
import ju0.u;
import ju0.v;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import wz4.l;
import yw0.p;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingVideoMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/v;", "Lju0/u;", "downloadViewModel", "Loh5/f0;", "setVideoDownloadUI", "", "visibility", "setOriginVideoStatusAreaVisibility", "Lhl/t;", "g", "Lhl/t;", "getHolder", "()Lhl/t;", "setHolder", "(Lhl/t;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingVideoMvvmView extends MvvmView<v> {

    /* renamed from: f */
    public final int f191835f;

    /* renamed from: g, reason: from kotlin metadata */
    public t holder;

    /* renamed from: h */
    public final l f191837h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingVideoMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final void setVideoDownloadUI(u uVar) {
        if (!uVar.f284269d && !uVar.f284270e) {
            t holder = getHolder();
            if (holder.f262950m == null) {
                holder.f262950m = (FrameLayout) holder.f262938a.findViewById(R.id.tjg);
            }
            holder.f262950m.setVisibility(8);
            return;
        }
        t holder2 = getHolder();
        if (holder2.f262950m == null) {
            holder2.f262950m = (FrameLayout) holder2.f262938a.findViewById(R.id.tjg);
        }
        holder2.f262950m.setVisibility(0);
        if (uVar.f284269d) {
            getHolder().n().setVisibility(0);
            TextView textViewN = getHolder().n();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(uVar.f284273h);
            sb6.append('%');
            textViewN.setText(sb6.toString());
            t holder3 = getHolder();
            if (holder3.f262951n == null) {
                holder3.f262951n = (LinearLayout) holder3.f262938a.findViewById(R.id.u4a);
            }
            holder3.f262951n.setVisibility(8);
            return;
        }
        getHolder().n().setVisibility(8);
        t holder4 = getHolder();
        if (holder4.f262951n == null) {
            holder4.f262951n = (LinearLayout) holder4.f262938a.findViewById(R.id.u4a);
        }
        holder4.f262951n.setVisibility(0);
        t holder5 = getHolder();
        if (holder5.f262947j == null) {
            holder5.f262947j = (TextView) holder5.f262938a.findViewById(R.id.snj);
        }
        holder5.f262947j.setText(uVar.f284271f);
        t holder6 = getHolder();
        if (holder6.f262947j == null) {
            holder6.f262947j = (TextView) holder6.f262938a.findViewById(R.id.snj);
        }
        TextView textView = holder6.f262947j;
        t holder7 = getHolder();
        if (holder7.f262955r == null) {
            holder7.f262955r = (FrameLayout) holder7.f262938a.findViewById(R.id.tqv);
        }
        textView.setVisibility(holder7.f262955r.getWidth() > this.f191835f ? 0 : 8);
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e0d, (ViewGroup) this, false);
        setHolder(new t(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        f0 f0Var;
        v vVar = (v) pVar2;
        if (vVar == null) {
            return;
        }
        Bitmap bitmap = vVar.f284274d;
        if (bitmap != null) {
            getHolder().b().setImageBitmap(bitmap);
            getHolder().c().setLayoutParams(new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight()));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            di5.l lVar = vVar.f284275e;
            if (lVar != null) {
                ImageView imageViewB = getHolder().b();
                o.f(imageViewB, "getChattingContentIv(...)");
                lVar.invoke(imageViewB);
            }
            getHolder().c().setLayoutParams(new FrameLayout.LayoutParams(getHolder().b().getLayoutParams().width, getHolder().b().getLayoutParams().height));
        }
        ImageView imageViewB2 = getHolder().b();
        l lVar2 = this.f191837h;
        imageViewB2.removeOnLayoutChangeListener(lVar2);
        getHolder().b().addOnLayoutChangeListener(lVar2);
        int i16 = vVar.f284278h;
        if (vVar.f284276f) {
            getHolder().k().setText(x8.e0(vVar.f284279i));
            getHolder().d().setText(x8.u(vVar.f284280m));
            getHolder().l().setImageDrawable(a.i(getContext(), R.raw.shortvideo_play_btn));
            getHolder().j().setVisibility(8);
            getHolder().m().setVisibility(8);
            m2.j("MicroMsg.ChattingVideoMvvmView", "video status %d", Integer.valueOf(i16));
            if (i16 == 104 || i16 == 103) {
                if (vVar.f284286s) {
                    getHolder().j().setVisibility(0);
                    getHolder().m().setVisibility(0);
                    getHolder().d().setText((CharSequence) null);
                    getHolder().k().setText((CharSequence) null);
                    getHolder().l().setImageDrawable(null);
                    setOriginVideoStatusAreaVisibility(8);
                } else {
                    if (getHolder().j() != null) {
                        getHolder().j().setVisibility(8);
                    }
                    if (getHolder().m() != null) {
                        getHolder().m().setVisibility(8);
                    }
                    getHolder().l().setVisibility(8);
                    if (b3.s()) {
                        setOriginVideoStatusAreaVisibility(0);
                        getHolder().i().setVisibility(8);
                        getHolder().f().setImageResource(R.raw.icons_filled_pause);
                        getHolder().g().setHasPause(true);
                        getHolder().g().setProgress(vVar.f284288u);
                    } else {
                        setOriginVideoStatusAreaVisibility(8);
                    }
                }
                m2.j("MicroMsg.ChattingVideoMvvmView", "status begin", null);
            } else if (i16 == 105 || vVar.f284277g || i16 == 198 || vVar.f284281n) {
                if (b3.s()) {
                    getHolder().l().setVisibility(8);
                    setOriginVideoStatusAreaVisibility(0);
                    getHolder().f().setImageResource(R.raw.app_attach_file_arrow_up);
                    getHolder().g().setProgress(vVar.f284288u);
                    getHolder().g().setHasPause(false);
                    if (i16 == 105) {
                        getHolder().i().setVisibility(8);
                    }
                } else {
                    setOriginVideoStatusAreaVisibility(8);
                    getHolder().l().setVisibility(0);
                }
                m2.j("MicroMsg.ChattingVideoMvvmView", "status pause", null);
            } else if (i16 != 106) {
                setOriginVideoStatusAreaVisibility(8);
                getHolder().l().setVisibility(0);
                m2.j("MicroMsg.ChattingVideoMvvmView", "status gone", null);
            } else if (vVar.f284287t) {
                getHolder().j().setVisibility(0);
                getHolder().m().setVisibility(0);
                if (!b3.s()) {
                    getHolder().d().setText((CharSequence) null);
                }
                getHolder().k().setText((CharSequence) null);
                getHolder().l().setImageDrawable(null);
                setOriginVideoStatusAreaVisibility(8);
            }
        } else {
            getHolder().k().setText(x8.e0(vVar.f284279i));
            getHolder().d().setText(x8.u(vVar.f284280m));
            if (i16 == 199) {
                getHolder().l().setImageDrawable(a.i(getContext(), R.raw.shortvideo_play_btn));
            } else {
                getHolder().l().setImageDrawable(a.i(getContext(), R.raw.shortvideo_play_btn));
                getHolder().k().setVisibility(8);
            }
            if (vVar.f284282o) {
                getHolder().e().setVisibility(0);
                getHolder().e().setProgress(vVar.f284284q);
            } else {
                getHolder().e().setVisibility(8);
                t holder = getHolder();
                if (holder.f262946i == null) {
                    holder.f262946i = (WeImageView) holder.f262938a.findViewById(R.id.bq5);
                }
                holder.f262946i.setVisibility(vVar.f284283p ? 0 : 8);
            }
            setVideoDownloadUI(vVar.f284285r);
            setOriginVideoStatusAreaVisibility(8);
        }
        if (b3.s()) {
            getHolder().h().setOnClickListener(vVar.f284289v);
            getHolder().h().setClickable(true);
            getHolder().h().setFocusable(true);
        }
        View.OnClickListener onClickListener = vVar.f284290w;
        if (onClickListener != null) {
            getHolder().a().setOnClickListener(onClickListener);
        }
        View.OnLongClickListener onLongClickListener = vVar.f284291x;
        if (onLongClickListener != null) {
            getHolder().a().setOnLongClickListener(onLongClickListener);
        }
        View.OnTouchListener onTouchListener = vVar.f284292y;
        if (onTouchListener != null) {
            getHolder().a().setOnTouchListener(onTouchListener);
        }
    }

    public final t getHolder() {
        t tVar = this.holder;
        if (tVar != null) {
            return tVar;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(t tVar) {
        o.g(tVar, "<set-?>");
        this.holder = tVar;
    }

    public final void setOriginVideoStatusAreaVisibility(int i16) {
        getHolder().h().setVisibility(i16);
        getHolder().i().setVisibility(i16);
        getHolder().f().setVisibility(i16);
        getHolder().g().setVisibility(i16);
    }

    public /* synthetic */ ChattingVideoMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingVideoMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f191835f = lk.a(a3.f181960a, 74);
        this.f191837h = new l(this);
    }
}
