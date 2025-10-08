package xp4;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.ad;

/* loaded from: classes7.dex */
public class h1 {

    /* renamed from: a */
    public final Context f425978a;

    /* renamed from: b */
    public final com.tencent.mm.ui.widget.dialog.f0 f425979b;

    /* renamed from: c */
    public com.tencent.mm.ui.widget.dialog.g0 f425980c;

    /* renamed from: d */
    public String f425981d = null;

    /* renamed from: e */
    public DialogInterface.OnDismissListener f425982e;

    public h1(Context context) {
        this.f425978a = context;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        this.f425979b = f0Var;
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.A = false;
        aVar.B = false;
        aVar.f198331o = new g1(this);
    }

    public h1 a(com.tencent.mm.ui.widget.dialog.g gVar) {
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = this.f425979b.a();
        this.f425980c = g0VarA;
        DialogInterface.OnDismissListener onDismissListener = this.f425982e;
        if (onDismissListener != null) {
            g0VarA.setOnDismissListener(onDismissListener);
        }
        i1.d(this.f425978a, this.f425980c, this.f425981d, null, gVar, gVar);
        return this;
    }

    public h1 b(com.tencent.mm.ui.widget.dialog.f fVar) {
        this.f425979b.f198396b.f198330n = fVar;
        return this;
    }

    public h1 c(View view) {
        this.f425979b.f198396b.L = view;
        return this;
    }

    public h1 d(Bitmap bitmap, int i16) {
        com.tencent.mm.ui.widget.dialog.a aVar = this.f425979b.f198396b;
        aVar.f198333q = bitmap;
        aVar.D = true;
        aVar.T = i16;
        aVar.C = false;
        aVar.H = new w0(bitmap);
        return this;
    }

    public h1 e(String str) {
        View viewInflate = ad.b(this.f425978a).inflate(R.layout.bxv, (ViewGroup) null);
        AbsEmojiView absEmojiView = (AbsEmojiView) viewInflate.findViewById(R.id.czc);
        com.tencent.mm.ui.widget.dialog.f0 f0Var = this.f425979b;
        if (absEmojiView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "Error , emoji imageView is null !!", null);
        } else if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "Error , emoji msg path is null !!", null);
        } else {
            EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(str);
            if (str.indexOf(47) == -1) {
                uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
                nt1.b0.a();
                ((cu1.h) aVarAa).getClass();
                str = EmojiLogic.p(ru1.m.g(), "", str);
            }
            if (emojiInfoN != null) {
                absEmojiView.setEmojiInfo(emojiInfoN);
            } else {
                absEmojiView.setImageFilePath(str);
            }
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.L = viewInflate;
            aVar.R = 1;
        }
        f0Var.f198396b.C = false;
        return this;
    }

    public h1 f(EmojiInfo emojiInfo, String str) {
        Context context = this.f425978a;
        View viewInflate = ad.b(context).inflate(R.layout.bxv, (ViewGroup) null);
        EmojiStatusView emojiStatusView = (EmojiStatusView) viewInflate.findViewById(R.id.czc);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dbk);
        com.tencent.mm.ui.widget.dialog.f0 f0Var = this.f425979b;
        if (emojiStatusView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "Error , emoji imageView is null !!", null);
        } else if (emojiInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "Error , emoji msg path is null !!", null);
        } else {
            if (!TextUtils.isEmpty(str)) {
                textView.setVisibility(0);
                textView.setText(String.format(context.getResources().getString(R.string.j5d), str));
            }
            emojiStatusView.setEmojiInfo(emojiInfo);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.L = viewInflate;
            aVar.R = 1;
        }
        f0Var.f198396b.C = false;
        return this;
    }

    public h1 g(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        com.tencent.mm.ui.widget.dialog.f0 f0Var = this.f425979b;
        f0Var.f198396b.f198322f = zBooleanValue;
        if (bool.booleanValue()) {
            f0Var.f198396b.f198320d = this.f425978a.getString(R.string.bb0);
        }
        return this;
    }

    public h1 h(boolean z16) {
        this.f425979b.f198396b.C = z16;
        return this;
    }

    public h1 i(String str) {
        Context context = this.f425978a;
        is4.a.b(context, (int) (is4.a.q(context) * 14.0f));
        if (!x8.K0(str)) {
            this.f425979b.f198396b.f198336t = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, str.toString());
        }
        return this;
    }

    public h1 j(int i16) {
        this.f425981d = this.f425978a.getResources().getString(i16);
        return this;
    }

    public void k() {
        this.f425980c.show();
    }

    public h1 l(Object obj) {
        Context context = this.f425978a;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = this.f425979b;
        i1.g(context, f0Var, obj);
        f0Var.f198396b.C = true;
        return this;
    }
}
