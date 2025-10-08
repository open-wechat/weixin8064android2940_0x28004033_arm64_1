package l74;

import android.text.Editable;
import android.view.View;
import b32.h;
import b32.s1;
import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.pigeon.ting.CommentInputResult;
import di5.l;
import j42.s;
import j42.x;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.o;
import nt0.kc;
import nt0.w1;
import pp2.f5;
import rt.a0;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f296454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentInfo f296455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f296456f;

    public c(f fVar, FinderCommentInfo finderCommentInfo, l lVar) {
        this.f296454d = fVar;
        this.f296455e = finderCommentInfo;
        this.f296456f = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        q0 q0VarQ0;
        String strC;
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/TingCommentController$setCommentFooterReplyBtnListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f296454d;
        TingCommentFooter tingCommentFooter = fVar.f296467d;
        MMEditText editText = tingCommentFooter != null ? tingCommentFooter.getEditText() : null;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/ting/comment/TingCommentController$setCommentFooterReplyBtnListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((f5) n0.c(f5.class)).getClass();
        String username = s.d(a3.f181960a, fVar.f296470g);
        String strC2 = s.c(a3.f181960a, fVar.f296470g);
        long jC = kc.c();
        FinderCommentInfo finderCommentInfo = this.f296455e;
        Long lValueOf = Long.valueOf(finderCommentInfo != null ? finderCommentInfo.getCommentId() : 0L);
        String username2 = finderCommentInfo != null ? finderCommentInfo.getUsername() : null;
        String nickname = finderCommentInfo != null ? finderCommentInfo.getNickname() : null;
        int i16 = fVar.f296470g;
        boolean zA = x.a(finderCommentInfo != null ? finderCommentInfo.getDisplayFlag() : 0);
        o.g(username, "username");
        FinderCommentInfo finderCommentInfo2 = new FinderCommentInfo();
        finderCommentInfo2.setCommentId(0L);
        finderCommentInfo2.setDisplayid(0L);
        if (i16 == 1) {
            finderCommentInfo2.setUsername(username);
            ((f5) n0.c(f5.class)).getClass();
            s1 s1VarB = h.f11556a.b(((k00.f) ((l00.e) n0.c(l00.e.class))).sa(a3.f181960a));
            finderCommentInfo2.setHeadUrl(s1VarB != null ? s1VarB.getAvatarUrl() : "");
        } else {
            finderCommentInfo2.setUsername(w1.s());
            ((w) ((a0) n0.c(a0.class))).getClass();
            r0 r0VarMa = b1.ma();
            if (r0VarMa != null && (q0VarQ0 = r0VarMa.q0(finderCommentInfo2.getUsername())) != null) {
                String strC3 = q0VarQ0.c();
                if (!(strC3 == null || strC3.length() == 0) ? (strC = q0VarQ0.c()) == null : (strC = q0VarQ0.d()) == null) {
                    strC = "";
                }
                finderCommentInfo2.setHeadUrl(strC);
            }
        }
        finderCommentInfo2.setContent(string);
        finderCommentInfo2.setNickname(strC2);
        finderCommentInfo2.setCreatetime(kc.a() / 1000);
        finderCommentInfo2.setDisplayFlag(i16 == 1 ? 8 : 0);
        if (lValueOf != null) {
            lValueOf.longValue();
            finderCommentInfo2.setReplyCommentId(lValueOf.longValue());
            finderCommentInfo2.setReply_username(username2 == null ? "" : username2);
            finderCommentInfo2.setReplyNickname(nickname == null ? "" : nickname);
            if (zA) {
                finderCommentInfo2.setDisplayFlag(finderCommentInfo2.getDisplayFlag() | 16);
            }
        }
        finderCommentInfo2.setClient_id(String.valueOf(jC));
        finderCommentInfo2.setExtFlag(1);
        long j16 = fVar.f296470g == 2 ? 2L : 3L;
        byte[] byteArray = finderCommentInfo2.toByteArray();
        Long lValueOf2 = Long.valueOf(j16);
        o.d(byteArray);
        this.f296456f.invoke(Result.m310boximpl(Result.m311constructorimpl(new CommentInputResult(string, lValueOf2, byteArray))));
        f.b(fVar);
        ie0.a.h(this, "com/tencent/mm/plugin/ting/comment/TingCommentController$setCommentFooterReplyBtnListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
