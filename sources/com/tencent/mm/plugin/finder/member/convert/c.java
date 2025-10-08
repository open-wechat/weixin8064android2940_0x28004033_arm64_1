package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.v2;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import s65.x;
import to2.d1;

/* loaded from: classes2.dex */
public final class c extends jd0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.member.question.c f114204a;

    /* renamed from: b, reason: collision with root package name */
    public final AppCompatActivity f114205b;

    /* renamed from: c, reason: collision with root package name */
    public final String f114206c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f114207d;

    /* renamed from: e, reason: collision with root package name */
    public final int f114208e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f114209f;

    public c(com.tencent.mm.plugin.finder.member.question.c cVar, AppCompatActivity appCompatActivity, String authorFinderUsername, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f114204a = cVar;
        this.f114205b = appCompatActivity;
        this.f114206c = authorFinderUsername;
        this.f114207d = z16;
        this.f114208e = i16;
        this.f114209f = oh5.h.a(new b(this));
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public s b(di5.l lVar) {
        return new s() { // from class: com.tencent.mm.plugin.finder.member.convert.MemberCommonConfig$DynamicConvertFactory
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == -19) {
                    return new k(this.this$0.f114206c);
                }
                if (type == -17) {
                    return new a();
                }
                if (type == 4) {
                    c cVar = this.this$0;
                    return new r(cVar.f114204a, cVar.f114205b, cVar.f114206c, cVar.f114207d, cVar.f114208e);
                }
                if (type == 1) {
                    c cVar2 = this.this$0;
                    return new n(cVar2.f114204a, cVar2.f114205b, cVar2.f114206c, cVar2.f114207d, cVar2.f114208e);
                }
                if (type == 2) {
                    c cVar3 = this.this$0;
                    return new i(cVar3.f114204a, cVar3.f114205b, cVar3.f114206c, cVar3.f114207d, cVar3.f114208e);
                }
                this.this$0.getClass();
                j42.k.a("Finder.FinderMemberQAConfig", type);
                return new l2();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        int iA = x.a(this.f114205b, 20.0f);
        oh5.g gVar = this.f114209f;
        return this.f114207d ? new nf2.r(new ColorDrawable(a3.a(R.color.BW_97)), new int[]{iA, 0, iA, 0}, ((Number) ((oh5.n) gVar).getValue()).intValue()) : new nf2.r(new ColorDrawable(a3.a(R.color.BW_97)), new int[]{0, 0, 0, 0}, ((Number) ((oh5.n) gVar).getValue()).intValue());
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        MemberCommonConfig$getLayoutManager$1 memberCommonConfig$getLayoutManager$1 = new MemberCommonConfig$getLayoutManager$1(context);
        if (this.f114207d) {
            memberCommonConfig$getLayoutManager$1.C = false;
        }
        return memberCommonConfig$getLayoutManager$1;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((d1) z.f207384a.a(context).a(d1.class)).f366194n;
    }
}
