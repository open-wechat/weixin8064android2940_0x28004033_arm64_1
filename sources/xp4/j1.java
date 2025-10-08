package xp4;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.y9;
import com.tencent.mm.vfs.w6;
import tw4.d5;
import wq4.xj5;

@cv4.b
/* loaded from: classes7.dex */
public class j1 extends bv4.w implements qo4.o1 {
    public d5 aa(y9 y9Var, Bitmap bitmap, String str, String str2, String str3, String str4, String str5, com.tencent.mm.ui.widget.dialog.g gVar) {
        ImageView imageView;
        View viewInflate = ((LayoutInflater) y9Var.x().getSystemService("layout_inflater")).inflate(R.layout.a06, (ViewGroup) null);
        d5 d5Var = new d5(viewInflate, -1, -1);
        i1.c(viewInflate, gVar, d5Var);
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem8 fail,title or  message is empty", null);
            return null;
        }
        i1.f(viewInflate, R.id.c_o, str2, false, 0);
        NoMeasuredTextView noMeasuredTextView = (NoMeasuredTextView) viewInflate.findViewById(R.id.c_k);
        noMeasuredTextView.setShouldEllipsize(true);
        noMeasuredTextView.i(0, y9Var.x().getResources().getDimension(R.dimen.k) * is4.a.q(y9Var.x()));
        noMeasuredTextView.setTextColor(is4.a.e(y9Var.x(), R.color.a0c));
        if (x8.K0(str)) {
            qt1.r rVar = (qt1.r) bv4.n0.c(qt1.r.class);
            AppCompatActivity appCompatActivityX = y9Var.x();
            ((nt1.b) rVar).getClass();
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(appCompatActivityX, str3));
        } else {
            qt1.r rVar2 = (qt1.r) bv4.n0.c(qt1.r.class);
            AppCompatActivity appCompatActivityX2 = y9Var.x();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            ((nt1.b) rVar2).getClass();
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(appCompatActivityX2, strC));
        }
        i1.f(viewInflate, R.id.c_g, str4, true, 8);
        Button button = (Button) viewInflate.findViewById(R.id.c_6);
        if (!x8.K0(str5)) {
            button.setText(str5);
        }
        button.setOnClickListener(new e1(gVar, viewInflate, d5Var));
        if (!x8.K0(str)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) viewInflate.findViewById(R.id.c_m), str);
        } else if (bitmap != null && (imageView = (ImageView) viewInflate.findViewById(R.id.c_m)) != null) {
            if (bitmap.isRecycled()) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageBitmap(bitmap);
                d5Var.setOnDismissListener(new u0(bitmap));
            }
        }
        i1.h(y9Var, d5Var);
        return d5Var;
    }

    public void da(y9 y9Var, String str, String str2, String str3, com.tencent.mm.ui.widget.dialog.g gVar) {
        h1 h1Var = new h1(y9Var.x());
        h1Var.l(str);
        com.tencent.mm.ui.widget.dialog.a aVar = h1Var.f425979b.f198396b;
        aVar.A = true;
        aVar.B = true;
        h1Var.i(str2);
        h1Var.g(Boolean.FALSE);
        h1Var.f425981d = str3;
        h1Var.a(gVar);
        h1Var.k();
    }

    public void fa(Context context, final String str, byte[] bArr, com.tencent.mm.ui.widget.dialog.g gVar, int i16, final long j16, byte[] bArr2, final qo4.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ConfirmDialogSerirvce", "showEmojiTransmitDialogForTagSearch", null);
        xj5 xj5Var = new xj5();
        try {
            xj5Var.parseFrom(bArr);
        } catch (Exception unused) {
        }
        ((com.tencent.mm.feature.emoji.z1) ((j6) bv4.n0.c(j6.class))).getClass();
        String strP = EmojiLogic.p(ru1.m.g(), "", xj5Var.f414387d);
        if (bArr2 != null) {
            w6.T(strP, bArr2, 0, bArr2.length);
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(xj5Var.f414387d);
        if (emojiInfoX1 == null) {
            emojiInfoX1 = new EmojiInfo();
            emojiInfoX1.field_md5 = xj5Var.f414387d;
            emojiInfoX1.field_catalog = 65;
            emojiInfoX1.field_type = com.tencent.mm.sdk.platformtools.y1.c(strP) ? 2 : 1;
            emojiInfoX1.field_groupId = xj5Var.f414389f;
            emojiInfoX1.field_size = (int) w6.l(strP);
            emojiInfoX1.field_temp = 1;
            emojiInfoX1.field_activityid = xj5Var.f414392i;
            emojiInfoX1.field_designerID = xj5Var.f414391h;
            emojiInfoX1.field_thumbUrl = xj5Var.f414390g;
            if (x8.K0(xj5Var.f414399s)) {
                emojiInfoX1.field_cdnUrl = xj5Var.f414398r;
            } else {
                emojiInfoX1.field_encrypturl = xj5Var.f414398r;
                emojiInfoX1.field_aeskey = xj5Var.f414399s;
            }
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().c().R0(emojiInfoX1);
        } else if (x8.K0(emojiInfoX1.field_groupId) && !x8.K0(xj5Var.f414389f)) {
            emojiInfoX1.field_groupId = xj5Var.f414389f;
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().c().F3(emojiInfoX1);
        }
        if (bArr2 == null) {
            final EmojiInfo emojiInfo = emojiInfoX1;
            up.h.f374649a.e(emojiInfoX1, new yp.p() { // from class: xp4.j1$$a
                @Override // yp.p
                public final void a(boolean z16) {
                    final EmojiInfo emojiInfo2 = emojiInfo;
                    final String str2 = str;
                    final long j17 = j16;
                    final qo4.n1 n1Var2 = n1Var;
                    if (n1Var2 != null) {
                        new kq.v(emojiInfo2, new kq.i() { // from class: xp4.j1$$b
                            @Override // kq.i
                            public final void onResult(int i17, String str3) {
                                n1Var2.a(str2, emojiInfo2, i17 == 0, j17);
                            }
                        });
                    } else if (z16) {
                        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().Z(str2, emojiInfo2, null, null);
                    }
                }
            });
        } else if (n1Var != null) {
            n1Var.a(str, emojiInfoX1, true, j16);
        } else {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().Z(str, emojiInfoX1, null, null);
        }
    }

    public void ga(Context context, String str, String str2, String str3, com.tencent.mm.ui.widget.dialog.g gVar) {
        h1 h1Var = new h1(context);
        h1Var.l(str);
        h1Var.i(str2);
        h1Var.g(Boolean.TRUE);
        h1Var.f425979b.f198396b.Q = 2;
        h1Var.f425981d = str3;
        h1Var.a(gVar);
        h1Var.k();
    }

    public com.tencent.mm.ui.widget.dialog.g0 ma(Context context, String str, Bitmap bitmap, String str2, int i16, com.tencent.mm.ui.widget.dialog.g gVar) {
        h1 h1Var = new h1(context);
        h1Var.d(bitmap, i16);
        h1Var.l(str);
        h1Var.g(Boolean.TRUE);
        h1Var.h(false);
        h1Var.f425981d = str2;
        h1Var.a(gVar);
        return h1Var.f425980c;
    }

    public void sa(Context context, String str, String str2, com.tencent.mm.ui.widget.dialog.g gVar, com.tencent.mm.ui.widget.dialog.f fVar, DialogInterface.OnDismissListener onDismissListener) {
        h1 h1Var = new h1(context);
        h1Var.l(str);
        h1Var.g(Boolean.TRUE);
        h1Var.h(false);
        h1Var.i(str2);
        com.tencent.mm.ui.widget.dialog.a aVar = h1Var.f425979b.f198396b;
        aVar.A = false;
        aVar.B = false;
        h1Var.f425982e = onDismissListener;
        h1Var.b(fVar);
        h1Var.j(R.string.ya);
        h1Var.a(new k1(this, gVar));
        h1Var.k();
    }
}
