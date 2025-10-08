package defpackage;

import android.content.ContentValues;
import com.tencent.mm.autogen.events.UniCommentChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.lz;
import fm2.a;
import fm2.b;
import gl.eb;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.z;

/* loaded from: classes2.dex */
public final class t extends l0 {

    /* renamed from: f */
    public static final s f360018f = new s(null);

    /* renamed from: g */
    public static final String[] f360019g;

    /* renamed from: h */
    public static final String f360020h;

    /* renamed from: i */
    public static final String[] f360021i;

    /* renamed from: d */
    public final i0 f360022d;

    /* renamed from: e */
    public final String f360023e;

    static {
        e0 e0Var = b.L;
        f360019g = new String[]{l0.getCreateSQLs(b.L, "UniAction")};
        f360020h = "UniAction";
        String[] INDEX_CREATE = eb.f249238u;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        List listX0 = z.x0(INDEX_CREATE);
        ArrayList arrayList = (ArrayList) listX0;
        arrayList.add("CREATE INDEX IF NOT EXISTS " + b.M + " ON UniAction ( actionType,state,postTime )");
        arrayList.add("CREATE INDEX IF NOT EXISTS " + b.N + " ON UniAction (actionType,feedId, postTime)");
        f360021i = (String[]) listX0.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i0 db6) {
        super(db6, b.L, "UniAction", f360021i);
        o.g(db6, "db");
        e0 e0Var = b.L;
        this.f360022d = db6;
        this.f360023e = "SELECT * FROM UniAction";
    }

    public final boolean G0(long j16) {
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z16 = this.f360022d.delete("UniAction", "localCommentId=?", new String[]{sb6.toString()}) > 0;
        m2.j("MicroMsg.TextStatus.TextStatusActionStorage", "removeUnsentComment " + j16 + " ret:" + z16, null);
        return z16;
    }

    public final boolean O0(long j16, a comment, boolean z16) {
        o.g(comment, "comment");
        ContentValues contentValuesConvertTo = comment.convertTo();
        contentValuesConvertTo.remove("rowid");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z17 = this.f360022d.e("UniAction", contentValuesConvertTo, "localCommentId=?", new String[]{sb6.toString()}) > 0;
        if (z16) {
            x0(comment.field_feedId, comment.y0(), comment.field_localCommentId, 3, comment);
        }
        return z17;
    }

    public final void x0(long j16, long j17, long j18, int i16, a aVar) {
        UniCommentChangeEvent uniCommentChangeEvent = new UniCommentChangeEvent();
        lz lzVar = uniCommentChangeEvent.f52248g;
        lzVar.f213551a = j16;
        lzVar.getClass();
        lzVar.getClass();
        lzVar.f213552b = i16;
        lzVar.f213553c = aVar;
        m2.j("MicroMsg.TextStatus.TextStatusActionStorage", "postEvent, feedId:" + j16 + ", commentId:" + j17 + ", localId:" + j18 + ", opType:" + i16, null);
        uniCommentChangeEvent.e();
    }
}
