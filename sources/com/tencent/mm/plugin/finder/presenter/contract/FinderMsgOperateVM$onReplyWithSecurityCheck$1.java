package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.j7;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import di5.a;
import fk2.f3;
import gl.dd;
import gm2.h;
import im2.l;
import j42.k;
import j42.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.kc;
import oh5.f0;
import sf2.j3;
import wq4.al2;
import wq4.z20;
import xp2.d;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$onReplyWithSecurityCheck$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgOperateVM f116070d;

    /* renamed from: e */
    public final /* synthetic */ j3 f116071e;

    /* renamed from: f */
    public final /* synthetic */ String f116072f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$onReplyWithSecurityCheck$1(FinderMsgOperateVM finderMsgOperateVM, j3 j3Var, String str) {
        super(0);
        this.f116070d = finderMsgOperateVM;
        this.f116071e = j3Var;
        this.f116072f = str;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        String username;
        j7 postContent;
        j7 postContent2;
        j7 postContent3;
        FinderMsgOperateVM finderMsgOperateVM = this.f116070d;
        int i16 = finderMsgOperateVM.f116052b;
        dd ddVar = this.f116071e.f355358d;
        if (!d.f425846a.a(FFmpegMetadataRetriever.METADATA_KEY_COMMENT)) {
            Context context = finderMsgOperateVM.f116051a;
            o.g(context, "context");
            boolean z16 = context instanceof MMFragmentActivity;
            IEmojiInfo iEmojiInfo = null;
            jz jzVar = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            String strB = finderMsgOperateVM.b(this.f116072f);
            FinderCommentFooter finderCommentFooter = finderMsgOperateVM.f116053c;
            z20 z20VarA = (finderCommentFooter == null || (postContent3 = finderCommentFooter.getPostContent()) == null) ? null : postContent3.a();
            FinderCommentFooter finderCommentFooter2 = finderMsgOperateVM.f116053c;
            int i17 = (finderCommentFooter2 == null || (postContent2 = finderCommentFooter2.getPostContent()) == null) ? 0 : postContent2.f124425c;
            if (!(strB == null || strB.length() == 0) || z20VarA != null) {
                FinderCommentFooter finderCommentFooter3 = finderMsgOperateVM.f116053c;
                FinderCommentEditText editText = finderCommentFooter3 != null ? finderCommentFooter3.getEditText() : null;
                LinkedList linkedListS = editText != null ? editText.s(ddVar.field_objectId) : null;
                if (linkedListS != null) {
                    Iterator it = linkedListS.iterator();
                    while (it.hasNext()) {
                        k.b((String) it.next());
                    }
                }
                FinderCommentInfo finderCommentInfo = new FinderCommentInfo();
                finderCommentInfo.setCommentId(ddVar.field_rootCommentId);
                h hVar = h.f254567a;
                g byteString = hVar.d(ddVar) ? ddVar.field_extInfo.getByteString(5) : null;
                int integer = hVar.d(ddVar) ? ddVar.field_extInfo.getInteger(6) : 0;
                FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
                FinderCommentFooter finderCommentFooter4 = finderMsgOperateVM.f116053c;
                if (finderCommentFooter4 != null && (postContent = finderCommentFooter4.getPostContent()) != null) {
                    iEmojiInfo = postContent.f124423a;
                }
                String strD = finderMsgContract.d(finderCommentFooter4, 7, null, i17, iEmojiInfo, null);
                l lVar = l.f270995d;
                long jC = kc.c();
                FinderContact finderContact = ddVar.field_authorContact;
                if (finderContact == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
                String str = username;
                long j16 = ddVar.field_objectId;
                String field_objectNonceId = ddVar.field_objectNonceId;
                o.f(field_objectNonceId, "field_objectNonceId");
                lVar.a(jC, str, j16, field_objectNonceId, strB, "", "", Long.valueOf(ddVar.field_commentId), ddVar.field_content, s.d(context, i16), s.c(context, i16), i16, false, finderCommentInfo, al2VarJ3, 7, new ArrayList(), linkedListS, i17, z20VarA, strD, new FinderMsgOperateVM$onReplyInter$2(finderMsgOperateVM, ddVar), byteString, integer);
                if (z16) {
                    al2 al2VarJ32 = ((jz) z.f207384a.a((AppCompatActivity) context).a(jz.class)).J3();
                    m mVarC = n0.c(f3.class);
                    o.f(mVarC, "getService(...)");
                    ((f3) mVarC).Jb(al2VarJ32, ddVar.field_objectId, 2, 0, 0, "", i16, (y61.h.CTRL_INDEX & 128) != 0 ? false : false, (y61.h.CTRL_INDEX & 256) != 0 ? false : false, (y61.h.CTRL_INDEX & 512) != 0 ? 0 : 0);
                }
            }
        }
        return f0.f319900a;
    }
}
