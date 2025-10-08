package qi2;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import wq4.ag2;

/* loaded from: classes2.dex */
public final class l extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public View f337377d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f337378e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f337379f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f337380g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f337381h;

    /* renamed from: i, reason: collision with root package name */
    public String f337382i;

    /* renamed from: m, reason: collision with root package name */
    public m f337383m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f337384n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f337378e = new ArrayList();
        this.f337379f = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f337380g = true;
        this.f337382i = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(qi2.l r8, sf2.q6 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof qi2.b
            if (r0 == 0) goto L16
            r0 = r10
            qi2.b r0 = (qi2.b) r0
            int r1 = r0.f337290f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f337290f = r1
            goto L1b
        L16:
            qi2.b r0 = new qi2.b
            r0.<init>(r8, r10)
        L1b:
            r5 = r0
            java.lang.Object r10 = r5.f337288d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f337290f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L79
            goto L72
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L79
            g32.l1 r1 = new g32.l1     // Catch: java.lang.Throwable -> L79
            android.app.Activity r8 = r8.getContext()     // Catch: java.lang.Throwable -> L79
            java.lang.String r10 = "context"
            kotlin.jvm.internal.o.g(r8, r10)     // Catch: java.lang.Throwable -> L79
            boolean r10 = r8 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L79
            r3 = 0
            if (r10 == 0) goto L59
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8     // Catch: java.lang.Throwable -> L79
            d05.z r10 = d05.z.f207384a     // Catch: java.lang.Throwable -> L79
            d05.v r8 = r10.a(r8)     // Catch: java.lang.Throwable -> L79
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r10 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r8 = r8.a(r10)     // Catch: java.lang.Throwable -> L79
            com.tencent.mm.plugin.finder.viewmodel.component.jz r8 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r8     // Catch: java.lang.Throwable -> L79
            goto L5a
        L59:
            r8 = r3
        L5a:
            if (r8 == 0) goto L60
            wq4.al2 r3 = r8.J3()     // Catch: java.lang.Throwable -> L79
        L60:
            r1.<init>(r9, r3)     // Catch: java.lang.Throwable -> L79
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f337290f = r2     // Catch: java.lang.Throwable -> L79
            r2 = r8
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L79
            if (r10 != r0) goto L72
            goto L85
        L72:
            wq4.d51 r10 = (wq4.d51) r10     // Catch: java.lang.Throwable -> L79
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L79
            goto L84
        L79:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L84:
            r0 = r8
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.l.B3(qi2.l, sf2.q6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View C3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.l.C3():android.view.View");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        byte[] byteArrayExtra = getContext().getIntent().getByteArrayExtra("paid_collection_info");
        if (byteArrayExtra != null) {
            com.tencent.mm.protobuf.f from = new ag2().parseFrom(byteArrayExtra);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPaidCollectionInfo");
            this.f337383m = new m((ag2) from);
        }
        this.f337382i = ah0.v.t(getIntent().getLongExtra("key_ref_object_id", 0L));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f337378e = new ArrayList();
        this.f337379f = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f337380g = true;
        this.f337382i = "";
    }
}
