package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(StoryGalleryView storyGalleryView) {
        super(0);
        this.f276328d = storyGalleryView;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c8  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r9 = this;
            com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView r0 = r9.f276328d
            j24.d r1 = r0.M
            r2 = 0
            if (r1 == 0) goto La
            boolean r1 = r1.D
            goto Lb
        La:
            r1 = r2
        Lb:
            r3 = 0
            if (r1 != 0) goto Lc8
            v14.v r1 = v14.w.f377876t
            e24.l r4 = r1.i()
            java.lang.String r1 = r1.e()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r1.length()
            r7 = 1
            if (r6 <= 0) goto L26
            r6 = r7
            goto L27
        L26:
            r6 = r2
        L27:
            if (r6 == 0) goto L6e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "select *,rowid from MMStoryInfo  "
            r6.<init>(r8)
            java.lang.String r1 = r4.x0(r1, r7)
            r6.append(r1)
            java.lang.String r1 = " AND "
            r6.append(r1)
            java.lang.String r1 = e24.l.f218058t
            r6.append(r1)
            r1 = 32
            r6.append(r1)
            java.lang.String r1 = e24.l.f218052n
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            r6 = 2
            ht4.i0 r4 = r4.f218065h
            android.database.Cursor r1 = r4.a(r1, r3, r6)
            if (r1 == 0) goto L6e
        L59:
            boolean r4 = r1.moveToNext()
            if (r4 == 0) goto L6b
            e24.j r4 = new e24.j
            r4.<init>()
            r4.convertFrom(r1)
            r5.add(r4)
            goto L59
        L6b:
            r1.close()
        L6e:
            int r1 = r5.size()
            r4 = 9
            java.lang.String r5 = ""
            if (r1 < r4) goto L8f
            android.content.Context r1 = r0.getContext()
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131777610(0x7f10584a, float:1.9186725E38)
            java.lang.String r0 = r0.getString(r2)
            tw4.e1.r(r1, r5, r0)
            goto Ld9
        L8f:
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_STORY_EDITOR_SHOW_FAV_TIP_BOOLEAN_SYNC
            boolean r1 = r1.o(r4, r7)
            if (r1 == 0) goto Lc8
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.x(r4, r2)
            android.content.Context r1 = r0.getContext()
            android.content.Context r2 = r0.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131777615(0x7f10584f, float:1.9186736E38)
            java.lang.String r2 = r2.getString(r3)
            j24.h1 r3 = new j24.h1
            r3.<init>(r0)
            tw4.e1.s(r1, r5, r2, r3)
            goto Ld9
        Lc8:
            c24.l r1 = r0.A
            if (r1 == 0) goto Ld9
            int r4 = r0.f162208u
            int r5 = r0.f162209v
            j24.d r0 = r0.M
            if (r0 == 0) goto Ld6
            boolean r2 = r0.D
        Ld6:
            r1.l(r4, r5, r2, r3)
        Ld9:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.j0.invoke():java.lang.Object");
    }
}
