package com.tencent.tinker.loader;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.tinker.loader.app.TinkerApplication;
import com.tencent.tinker.loader.shareutil.Guard;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class TinkerLoader extends AbstractTinkerLoader {
    private static final String TAG = "Tinker.TinkerLoader";
    private static Guard sProcessGuardRef;

    private boolean checkSafeModeCount(TinkerApplication tinkerApplication) {
        int safeModeCount = ShareTinkerInternals.getSafeModeCount(tinkerApplication);
        if (safeModeCount >= 2) {
            ShareTinkerInternals.setSafeModeCount(tinkerApplication, 0);
            return false;
        }
        tinkerApplication.setUseSafeMode(true);
        ShareTinkerInternals.setSafeModeCount(tinkerApplication, safeModeCount + 1);
        return true;
    }

    private void tryCleanObsoletePatches(TinkerApplication tinkerApplication) throws IOException {
        ShareTinkerLog.i(TAG, "try clean obsolete patches", new Object[0]);
        File patchDirectory = SharePatchFileUtil.getPatchDirectory(tinkerApplication);
        if (patchDirectory == null) {
            ShareTinkerLog.w(TAG, "tryCleanObsoletePatches:getPatchDirectory == null", new Object[0]);
        } else {
            ShareTinkerInternals.cleanPatchDirectoryWithGuard(patchDirectory, null);
            ShareTinkerLog.i(TAG, "tryCleanObsoletePatches: clean end, ok!", new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x0138, code lost:
    
        if (r15 != null) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x013a, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x013e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x013f, code lost:
    
        r4 = r15.isProtectedApp;
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_IS_PROTECTED_APP, r4);
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_USE_CUSTOM_PATCH, r15.useCustomPatch);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x014f, code lost:
    
        if (r11 == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0153, code lost:
    
        if (r15.isRemoveInterpretOATDir == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0155, code lost:
    
        r16 = r4;
        r19 = r11;
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.i(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles: isRemoveInterpretOATDir is true, try to delete interpret optimize files", new java.lang.Object[0]);
        r15.isRemoveInterpretOATDir = false;
        com.tencent.tinker.loader.shareutil.SharePatchInfo.rewritePatchInfoFileWithLock(r10, r15, r12);
        com.tencent.tinker.loader.shareutil.ShareTinkerInternals.killProcessExceptMain(r29);
        com.tencent.tinker.loader.shareutil.SharePatchFileUtil.deleteDirAsync((r3 + "/" + com.tencent.tinker.loader.shareutil.SharePatchFileUtil.getPatchVersionDirectory(r13)) + "/interpet");
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0195, code lost:
    
        r16 = r4;
        r19 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0199, code lost:
    
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_OLD_VERSION, r5);
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_NEW_VERSION, r13);
        r11 = r14.equals(com.tencent.tinker.loader.shareutil.ShareConstants.CHANING_DEX_OPTIMIZE_PATH);
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x01ad, code lost:
    
        if (com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isNullOrNil(r18) == false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x01af, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:version is blank, wait main process to restart", new java.lang.Object[0]);
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x01b9, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x01ba, code lost:
    
        r9 = r3 + "/" + r2;
        r1 = new java.io.File(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x01d5, code lost:
    
        if (r1.exists() != false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x01d7, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:onPatchVersionDirectoryNotFound", new java.lang.Object[0]);
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x01e4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x01e5, code lost:
    
        r4 = com.tencent.tinker.loader.shareutil.SharePatchFileUtil.getPatchVersionFile(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x01e9, code lost:
    
        if (r4 == null) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x01eb, code lost:
    
        r5 = new java.io.File(r1.getAbsolutePath(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x01f5, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x01fb, code lost:
    
        if (com.tencent.tinker.loader.shareutil.SharePatchFileUtil.isLegalFile(r5) != false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x01fd, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:onPatchVersionFileNotFound", new java.lang.Object[0]);
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x020a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x020b, code lost:
    
        r13 = new com.tencent.tinker.loader.shareutil.ShareSecurityCheck(r29);
        r4 = r26;
        r5 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.checkTinkerPackage(r29, r4, r5, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0217, code lost:
    
        if (r5 == 0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0219, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:checkTinkerPackage", new java.lang.Object[0]);
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_PACKAGE_PATCH_CHECK, r5);
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x022a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x022b, code lost:
    
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_PACKAGE_CONFIG, r13.getPackagePropertiesIfPresent());
        r21 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isTinkerEnabledForDex(r4);
        r23 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isArkHotRuning();
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x023f, code lost:
    
        if (r23 != false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0241, code lost:
    
        if (r21 == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0247, code lost:
    
        if (com.tencent.tinker.loader.TinkerDexLoader.checkComplete(r9, r13, r14, r30) != false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0249, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:dex check fail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x024f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0250, code lost:
    
        r25 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isTinkerEnabledForArkHot(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0255, code lost:
    
        if (r23 == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0257, code lost:
    
        if (r25 == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x025d, code lost:
    
        if (com.tencent.tinker.loader.TinkerArkHotLoader.checkComplete(r9, r13, r30) != false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x025f, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:dex check fail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0264, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0269, code lost:
    
        if (com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isTinkerEnabledForNativeLib(r4) == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x026f, code lost:
    
        if (com.tencent.tinker.loader.TinkerSoLoader.checkComplete(r9, r13, r30) != false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0271, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:native lib check fail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0279, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x027a, code lost:
    
        r4 = com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isTinkerEnabledForResource(r4);
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:isEnabledForResource:" + r4, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0295, code lost:
    
        if (r4 == false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x029b, code lost:
    
        if (com.tencent.tinker.loader.TinkerResourceLoader.checkComplete(r29, r9, r13, r30) != false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x029d, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:resource check fail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x02a5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x02aa, code lost:
    
        if (com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isVmArt() == false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x02b2, code lost:
    
        if (com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isSystemOTA(r15.fingerPrint) == false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x02b8, code lost:
    
        if (com.tencent.tinker.loader.shareutil.ShareTinkerInternals.isAfterAndroidO() != false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x02ba, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x02bc, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x02bd, code lost:
    
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_SYSTEM_OTA, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x02c2, code lost:
    
        if (r19 == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x02c4, code lost:
    
        if (r15 == false) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x02c6, code lost:
    
        r15.oldVersion = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x02ca, code lost:
    
        if (r11 == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x02cc, code lost:
    
        r15.oatDir = r14;
        r15.isRemoveInterpretOATDir = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x02d5, code lost:
    
        if (checkSafeModeCount(r29) != false) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x02d7, code lost:
    
        if (r19 == false) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x02d9, code lost:
    
        r15.oldVersion = "";
        r15.newVersion = "";
        r15.versionToRemove = "";
        com.tencent.tinker.loader.shareutil.SharePatchInfo.rewritePatchInfoFileWithLock(r10, r15, r12);
        com.tencent.tinker.loader.shareutil.ShareTinkerInternals.killProcessExceptMain(r29);
        com.tencent.tinker.loader.shareutil.SharePatchFileUtil.deleteDirAsync(r3 + "/" + r2);
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_EXCEPTION, new com.tencent.tinker.loader.TinkerRuntimeException("checkSafeModeCount fail"));
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -25);
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:checkSafeModeCount fail, patch was deleted.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0318, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0319, code lost:
    
        r1 = 0;
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:checkSafeModeCount fail, but we are not in main process, mark the patch to be deleted and continue load patch.", new java.lang.Object[0]);
        com.tencent.tinker.loader.shareutil.ShareTinkerInternals.cleanPatch(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0326, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0327, code lost:
    
        if (r4 == false) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x032d, code lost:
    
        if (com.tencent.tinker.loader.TinkerResourceLoader.loadTinkerResources(r29, r9, r30) != false) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x032f, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:onPatchLoadResourcesFail", new java.lang.Object[r1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0337, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x033d, code lost:
    
        if (r23 != false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x033f, code lost:
    
        if (r21 == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0341, code lost:
    
        r11 = -19;
        r14 = "tryLoadPatchFiles:onReWritePatchInfoCorrupted";
        r17 = r4;
        r18 = r5;
        r0 = com.tencent.tinker.loader.TinkerDexLoader.loadTinkerJars(r29, r9, r14, r30, r5, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0358, code lost:
    
        if (r18 == false) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x035a, code lost:
    
        r15.fingerPrint = android.os.Build.FINGERPRINT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x035e, code lost:
    
        if (r0 == false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0360, code lost:
    
        r1 = com.tencent.tinker.loader.shareutil.ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0363, code lost:
    
        r1 = "odex";
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0365, code lost:
    
        r15.oatDir = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x036b, code lost:
    
        if (com.tencent.tinker.loader.shareutil.SharePatchInfo.rewritePatchInfoFileWithLock(r10, r15, r12) != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x036d, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -19);
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, r14, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0376, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0377, code lost:
    
        r1 = 0;
        r30.putExtra(com.tencent.tinker.loader.shareutil.ShareIntentUtil.INTENT_PATCH_OAT_DIR, r15.oatDir);
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0381, code lost:
    
        r1 = 0;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0384, code lost:
    
        if (r0 != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0386, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:onPatchLoadDexesFail", new java.lang.Object[r1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x038e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x038f, code lost:
    
        r14 = "tryLoadPatchFiles:onReWritePatchInfoCorrupted";
        r17 = r4;
        r11 = -19;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0397, code lost:
    
        if (r23 == false) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0399, code lost:
    
        if (r25 == false) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x039f, code lost:
    
        if (com.tencent.tinker.loader.TinkerArkHotLoader.loadTinkerArkHot(r29, r9, r30) != false) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03a1, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:onPatchLoadArkApkFail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03aa, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x03ab, code lost:
    
        if (r21 != false) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x03ad, code lost:
    
        if (r25 == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03af, code lost:
    
        if (r17 == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03b1, code lost:
    
        com.tencent.tinker.loader.hotplug.ComponentHotplug.install(r29, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03b8, code lost:
    
        if (com.tencent.tinker.loader.AppInfoChangedBlocker.tryStart(r29) != false) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03ba, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles:AppInfoChangedBlocker install fail.", new java.lang.Object[0]);
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, -28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x03c8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x03c9, code lost:
    
        if (r19 == false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x03cb, code lost:
    
        if (r15 != false) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x03cd, code lost:
    
        if (r2 == false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x03d3, code lost:
    
        if (com.tencent.tinker.loader.shareutil.SharePatchInfo.rewritePatchInfoFileWithLock(r10, r15, r12) != false) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x03d5, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, r11);
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(com.tencent.tinker.loader.TinkerLoader.TAG, r14, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x03de, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x03df, code lost:
    
        r0 = 0;
        com.tencent.tinker.loader.shareutil.ShareTinkerInternals.killProcessExceptMain(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x03e4, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x03e5, code lost:
    
        com.tencent.tinker.loader.shareutil.ShareIntentUtil.setIntentReturnCode(r30, r0);
        com.tencent.tinker.loader.shareutil.ShareTinkerLog.i(com.tencent.tinker.loader.TinkerLoader.TAG, "tryLoadPatchFiles: load end, ok!", new java.lang.Object[r0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x03f0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void tryLoadPatchFilesInternal(com.tencent.tinker.loader.app.TinkerApplication r29, android.content.Intent r30, com.tencent.tinker.loader.shareutil.Guard[] r31) throws java.lang.NoSuchMethodException, java.io.IOException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.TinkerLoader.tryLoadPatchFilesInternal(com.tencent.tinker.loader.app.TinkerApplication, android.content.Intent, com.tencent.tinker.loader.shareutil.Guard[]):void");
    }

    @Override // com.tencent.tinker.loader.AbstractTinkerLoader
    public Intent tryLoad(TinkerApplication tinkerApplication) throws NoSuchMethodException, IOException, SecurityException {
        Guard guard;
        ShareTinkerLog.d(TAG, "tryLoad test test", new Object[0]);
        Intent intent = new Intent();
        Guard[] guardArr = new Guard[1];
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        tryLoadPatchFilesInternal(tinkerApplication, intent, guardArr);
        ShareIntentUtil.setIntentPatchCostTime(intent, SystemClock.elapsedRealtime() - jElapsedRealtime);
        if (ShareIntentUtil.getIntentReturnCode(intent) != 0 && (guard = guardArr[0]) != null) {
            guard.close();
        }
        sProcessGuardRef = guardArr[0];
        if (ShareTinkerInternals.isInMainProcess(tinkerApplication)) {
            tryCleanObsoletePatches(tinkerApplication);
        }
        return intent;
    }
}
