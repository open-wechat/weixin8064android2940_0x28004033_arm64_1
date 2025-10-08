package j24;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.StoryPageExposeStruct;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f276365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(StoryGalleryView storyGalleryView, Context context) {
        super(0);
        this.f276364d = storyGalleryView;
        this.f276365e = context;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        StoryGalleryView storyGalleryView = this.f276364d;
        if (storyGalleryView.D) {
            ArrayList arrayList = storyGalleryView.f162215z;
            int size = arrayList.size();
            int i16 = storyGalleryView.f162208u;
            if (i16 >= 0 && i16 < size) {
                int size2 = ((ArrayList) arrayList.get(i16)).size();
                int i17 = storyGalleryView.f162209v;
                if (i17 >= 0 && i17 < size2) {
                    Object obj = ((ArrayList) arrayList.get(storyGalleryView.f162208u)).get(storyGalleryView.f162209v);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    z14.f fVar = (z14.f) obj;
                    d dVar5 = storyGalleryView.M;
                    if (dVar5 != null) {
                        dVar5.dismiss();
                    }
                    storyGalleryView.M = new d(this.f276365e);
                    e24.j jVarR0 = v14.w.f377876t.i().R0(fVar.f441069e.f441075a);
                    if (jVarR0 != null) {
                        if (((jVarR0.field_localFlag & 4) != 0 ? jVarR0 : null) != null && (dVar4 = storyGalleryView.M) != null) {
                            dVar4.A = true;
                        }
                    }
                    if (jVarR0 != null) {
                        if (((jVarR0.field_storyID > 0L ? 1 : (jVarR0.field_storyID == 0L ? 0 : -1)) == 0 ? jVarR0 : null) != null && (dVar3 = storyGalleryView.M) != null) {
                            dVar3.E = false;
                        }
                    }
                    if (jVarR0 != null) {
                        if (((jVarR0.field_storyID > 0L ? 1 : (jVarR0.field_storyID == 0L ? 0 : -1)) == 0 || jVarR0.I0() ? jVarR0 : null) != null && (dVar2 = storyGalleryView.M) != null) {
                            dVar2.C = false;
                        }
                    }
                    if (storyGalleryView.getGalleryType() == q14.k.FavSelfStoryGallery && (dVar = storyGalleryView.M) != null) {
                        dVar.f276277z = false;
                    }
                    d dVar6 = storyGalleryView.M;
                    if (dVar6 != null) {
                        dVar6.B = (jVarR0 != null && ah0.v.y(jVarR0.field_itemStoryFlag, 4)) && !jVarR0.I0();
                    }
                    d dVar7 = storyGalleryView.M;
                    if (dVar7 != null) {
                        dVar7.D = jVarR0 != null && jVarR0.D0();
                    }
                    d dVar8 = storyGalleryView.M;
                    if ((dVar8 != null && dVar8.B) && dVar8 != null) {
                        dVar8.E = false;
                    }
                    if ((dVar8 != null && dVar8.D) && dVar8 != null) {
                        dVar8.C = false;
                    }
                    if (dVar8 != null) {
                        dVar8.f276274w = new k0(storyGalleryView);
                    }
                    if (dVar8 != null) {
                        dVar8.f276275x = new l0(storyGalleryView, fVar);
                    }
                    if (dVar8 != null) {
                        dVar8.f276276y = new m0(storyGalleryView);
                    }
                    if (dVar8 != null) {
                        new j0(storyGalleryView);
                        dVar8.getClass();
                    }
                    if (dVar8 != null) {
                        dVar8.show();
                    }
                    storyGalleryView.H = true;
                    d24.d dVar9 = d24.d.f207627a;
                    StoryPageExposeStruct storyPageExposeStruct = d24.d.f207628b;
                    storyPageExposeStruct.f57995d = 7L;
                    storyPageExposeStruct.f57996e = storyPageExposeStruct.b("StoryId", String.valueOf(jVarR0 != null ? Long.valueOf(jVarR0.field_storyID) : null), true);
                    dVar9.b();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
