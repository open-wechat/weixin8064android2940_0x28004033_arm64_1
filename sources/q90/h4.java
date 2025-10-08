package q90;

@cv4.b
/* loaded from: classes4.dex */
public final class h4 extends bv4.w implements r90.f4 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider aa(java.lang.String r9, int r10, java.lang.String r11, java.lang.String r12, int r13, java.util.ArrayList r14) {
        /*
            r8 = this;
            java.lang.String r0 = "getSnsEditRecordConfigProvider"
            java.lang.String r1 = "com.tencent.mm.feature.sns.RecordConfigProviderService"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "inputPath"
            kotlin.jvm.internal.o.g(r9, r2)
            java.lang.String r2 = "outputVideo"
            kotlin.jvm.internal.o.g(r11, r2)
            java.lang.String r2 = "outputThumb"
            kotlin.jvm.internal.o.g(r12, r2)
            java.lang.String r2 = "allSelectedPaths"
            kotlin.jvm.internal.o.g(r14, r2)
            com.tencent.mm.plugin.sns.statistics.k r2 = com.tencent.mm.plugin.sns.statistics.k.f155107a
            java.lang.String r3 = "com.tencent.mm.plugin.sns.statistics.RecordConfigProviderHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r3)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r9 = com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider.c(r9, r11, r12)
            r9.f146471w = r10
            com.tencent.mm.plugin.sns.statistics.d r10 = com.tencent.mm.plugin.sns.statistics.d.f155086a
            boolean r11 = r10.g()
            r12 = 1
            r11 = r11 ^ r12
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r9.f146469u = r11
            r11 = 2
            r9.F = r11
            android.os.Bundle r4 = r9.M
            java.lang.String r5 = "KEY_TEC_REPORTRemuxHevcEncode_SCENE"
            r4.putInt(r5, r13)
            java.lang.Class<iw1.e0> r13 = iw1.e0.class
            bv4.m r5 = bv4.n0.c(r13)
            iw1.e0 r5 = (iw1.e0) r5
            iw1.d0 r6 = iw1.d0.clicfg_composition_fix_aspect_ratio_enable
            oy1.e r5 = (oy1.e) r5
            boolean r5 = r5.Na(r6, r12)
            java.lang.String r6 = "key_fix_aspect_ratio"
            r4.putBoolean(r6, r5)
            java.lang.Class<w00.e> r4 = w00.e.class
            bv4.m r4 = bv4.n0.c(r4)
            java.lang.String r5 = "getService(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            w00.e r4 = (w00.e) r4
            r5 = 0
            r6 = 0
            boolean r4 = w00.e.tb(r4, r5, r12, r6)
            if (r4 == 0) goto L75
            android.os.Bundle r4 = r9.M
            java.lang.String r7 = "key_save_composition_info"
            r4.putBoolean(r7, r12)
        L75:
            android.os.Bundle r4 = r9.M
            java.lang.String r7 = "key_edit_enable_emoji_search"
            r4.putBoolean(r7, r12)
            r2.a(r9)
            android.os.Bundle r2 = r9.M
            java.lang.String r4 = "key_all_selected_paths"
            r2.putStringArrayList(r4, r14)
            android.os.Bundle r14 = r9.M
            v55.c1 r2 = v55.c1.f378898a
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsSingleVideoEditJumpMJ r4 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsSingleVideoEditJumpMJ
            r4.<init>()
            int r2 = r2.g(r4)
            if (r2 == r11) goto Laf
            r4 = 3
            if (r2 == r4) goto Lae
            bv4.m r13 = bv4.n0.c(r13)
            iw1.e0 r13 = (iw1.e0) r13
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsSingleVideoEditJumpMJ r2 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsSingleVideoEditJumpMJ
            r2.<init>()
            oy1.e r13 = (oy1.e) r13
            int r13 = r13.Ta(r2)
            if (r13 != r12) goto Lae
            goto Laf
        Lae:
            r12 = r5
        Laf:
            ei3.l.f221644a = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "updateJumpOnSnsSingleVideoEditor: "
            r12.<init>(r13)
            boolean r13 = ei3.l.f221644a
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "MicroMsg.EditorJumpSecondCutAppConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r6)
            boolean r12 = ei3.l.f221644a
            java.lang.String r13 = "key_show_entrance_jump_secondcut"
            r14.putBoolean(r13, r12)
            android.os.Bundle r12 = r9.M
            boolean r13 = r10.b()
            java.lang.String r14 = "key_use_music_panel_v2"
            r12.putBoolean(r14, r13)
            java.lang.String r12 = "getSnsAlbumVideoCompositionProvider"
            java.lang.String r13 = "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r13)
            boolean r10 = r10.c()
            if (r10 == 0) goto Led
            java.lang.String r10 = "com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout"
            r9.a(r11, r10)
        Led:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r13)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: q90.h4.aa(java.lang.String, int, java.lang.String, java.lang.String, int, java.util.ArrayList):com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider");
    }
}
