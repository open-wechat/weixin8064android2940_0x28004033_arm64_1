package v14;

import wq4.l26;
import wq4.x16;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a */
    public static final a0 f377843a = new a0();

    public final void a(String username, long j16, int i16, String str, String str2, long j17) {
        kotlin.jvm.internal.o.g(username, "username");
        e24.g gVarG = w.f377876t.g();
        String str3 = str == null ? "" : str;
        String str4 = str2 == null ? "" : str2;
        e24.f fVarR0 = gVarG.R0(username);
        if (fVarR0 == null) {
            fVarR0 = gVarG.S0(username);
        }
        boolean zY0 = fVarR0.y0();
        boolean zIsValid = fVarR0.isValid();
        if (((Boolean) ((e24.e) e24.f.X).invoke(Long.valueOf(fVarR0.field_syncId), Long.valueOf(j16))).booleanValue()) {
            fVarR0.field_updateTime = i16 * 1000;
        }
        fVarR0.field_syncId = j16;
        if (fVarR0.field_preloadStoryId != j16) {
            fVarR0.field_preloadStoryId = 0L;
            fVarR0.field_preloadMediaId = "";
            fVarR0.field_preLoadResource = 0L;
        }
        fVarR0.field_storyPostTime = i16;
        fVarR0.field_newThumbUrl = str3;
        fVarR0.field_newVideoUrl = str4;
        fVarR0.field_duration = j17;
        boolean zG1 = gVarG.g1(fVarR0);
        boolean zY02 = fVarR0.y0();
        boolean zIsValid2 = fVarR0.isValid();
        if (zG1 && zIsValid && !zIsValid2) {
            gVarG.doNotify("notify_story_invalid", 4, fVarR0);
            return;
        }
        if (zG1 && !zY0 && zY02) {
            gVarG.doNotify("notify_story_unread", 2, fVarR0);
            return;
        }
        if (zG1 && zY0 && !zY02) {
            gVarG.doNotify("notify_story_read", 1, fVarR0);
            return;
        }
        if (zG1 && !zIsValid && zIsValid2) {
            gVarG.doNotify("notify_story_valid", 5, fVarR0);
        } else if (zG1 && zY0 && zY02) {
            gVarG.doNotify("notify_story_unread", 2, fVarR0);
        }
    }

    public final void b(String username, e24.j jVar) {
        kotlin.jvm.internal.o.g(username, "username");
        if (jVar != null) {
            l26 l26VarG0 = jVar.G0();
            if (l26VarG0.f403696h.f406187e.size() <= 0 || ((x16) l26VarG0.f403696h.f406187e.get(0)).f413921h == null || ((x16) l26VarG0.f403696h.f406187e.get(0)).f413919f == null) {
                return;
            }
            f377843a.a(username, jVar.field_storyID, jVar.field_createTime, ((x16) l26VarG0.f403696h.f406187e.get(0)).f413921h, ((x16) l26VarG0.f403696h.f406187e.get(0)).f413919f, (long) (((x16) l26VarG0.f403696h.f406187e.get(0)).f413936z * 1000));
        }
    }
}
