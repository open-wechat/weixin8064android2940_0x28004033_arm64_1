package wi1;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.io.IOException;
import nt0.w1;
import pp2.f5;
import wq4.qx;

/* loaded from: classes4.dex */
public final class d extends a {
    public d() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        l lVar = l.f392195a;
        if (!lVar.a(c.f392190d, context, lVar.b())) {
            m2.e("MicroMsg.BizSchemeFinderFeed", "context self check fail!", null);
            return false;
        }
        qx qxVar = new qx();
        try {
            qxVar.parseFrom(actionBuffer.g());
            ((f5) n0.c(f5.class)).getClass();
            AppCompatActivity context2 = ui6.getContext();
            if (!((Boolean) ((o32.g) ((oh5.n) a20.f119155o6).getValue()).p()).booleanValue()) {
                m2.j("Finder.FinderOpenSdkApi", "openFeedWithFeedUrlInfo config disable!", null);
            } else if (context2 == null) {
                m2.j("Finder.FinderOpenSdkApi", "openFeedWithFeedUrlInfo context null", null);
            } else {
                m2.j("Finder.FinderOpenSdkApi", "openFeedWithFeedUrlInfo info:" + qxVar.toJSON(), null);
                boolean z16 = qxVar.getInteger(5) == 0;
                int integer = qxVar.getInteger(2);
                int integer2 = qxVar.getInteger(1);
                Intent intent = new Intent();
                intent.putExtra("from_user", w1.s());
                intent.putExtra("feed_encrypted_object_id", qxVar.getString(0));
                intent.putExtra("key_need_related_list", z16);
                intent.putExtra("key_comment_scene", integer2);
                intent.putExtra("key_reuqest_scene", integer);
                ((w6) ((f5) n0.c(f5.class))).Rb(qxVar.getInteger(3), qxVar.getInteger(4), integer2, intent);
                intent.putExtra("report_scene", 0);
                if (xp2.d.f425846a.b("entrance") != 0) {
                    ((j0) n0.c(j0.class)).qh(context2);
                } else {
                    ((j0) n0.c(j0.class)).Je(context2, intent, false);
                    yo3.l.INSTANCE.b(540999685);
                }
            }
            return true;
        } catch (IOException e16) {
            m2.e("MicroMsg.BizSchemeFinderFeed", "e = " + e16.getMessage(), null);
            return false;
        }
    }
}
